package render;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class RenderEngine {
    private static final Logger logger = LogManager.getLogger(RenderEngine.class);

    private final List<Transformation> transformations;
    private final Random random;
    private final long seed;
    private final TreeMap<Double, Transformation> scaleWeights;

    private double viewMinX;
    private double viewMinY;
    private double viewMaxX;
    private double viewMaxY;

    private static final int WARMUP_ITERATIONS = 1000;
    private static final int BOUNDS_ITERATIONS = 10000;
    private static final int LOG_INTERVAL = 1000000;

    private static final double START_X_POSITION = 0;
    private static final double START_Y_POSITION = 0;

    private RenderEngine(List<Transformation> transformations, Random random, long seed, TreeMap<Double, Transformation> scaleWeights) {
        this.transformations = transformations;
        this.random = random;
        this.seed = seed;
        this.scaleWeights = scaleWeights;
    }

    public static RenderEngine create(List<Transformation> transformations, long seed) {
        logger.info("Создание RenderEngine с seed = {}", seed);
        TreeMap<Double, Transformation> scaleWeights = getScaleWeights(transformations);
        RenderEngine engine = new RenderEngine(transformations, new Random(seed), seed, scaleWeights);
        engine.calculateBounds();
        return engine;
    }

    public Histogram render(int width, int height, long iterationsCount, int threadsCount) throws InterruptedException {
        logger.info("Начало рендеринга: {}x{}, {} итераций, {} потоков", width, height, iterationsCount, threadsCount);

        Histogram histogram = new Histogram(width, height);

        long iterationsCountForThread = iterationsCount / threadsCount;

        List<Thread> threads = createThreads(threadsCount, histogram, iterationsCountForThread);

        threads.forEach(Thread::start);

        for (Thread thread : threads) {
            thread.join();
        }

        return histogram;
    }

    private List<Thread> createThreads(int threadsCount, Histogram histogram, long iterationsCount) {
        List<Thread> threads = new ArrayList<>(threadsCount);
        for (int i = 0; i < threadsCount; i++) {
            threads.add(new Thread(() -> {
                Random currentRandom = new Random(seed);

                double[] startPoint = getStartCoordinates(currentRandom);
                double[] warmedPoint = warmup(startPoint[0], startPoint[1], currentRandom);

                render(histogram, iterationsCount, warmedPoint[0], warmedPoint[1], currentRandom);
            }));
        }

        return threads;
    }

    private double[] warmup(double x, double y, Random currentRandom) {
        logger.info("Прогрев ({} итераций)...", WARMUP_ITERATIONS);
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            Transformation transformation = getRandomTransformation(currentRandom);
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];
        }

        return new double[]{x, y};
    }

    private void render(Histogram histogram, long iterationsCount, double x, double y, Random currentRandom) {
        int width = histogram.getWidth();
        int height = histogram.getHeight();
        logger.info("Рендеринг начат для потока {}", Thread.currentThread());

        for (long iteration = 0; iteration < iterationsCount; iteration++) {
            Transformation transformation = getRandomTransformation(currentRandom);
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            if (isPointInView(x, y)) {
                int[] pixelCoordinates = getPixelCoordinates(x, y, width, height);
                logger.debug("Поток {} собирается зайти в addPoint", Thread.currentThread());
                histogram.addPoint(pixelCoordinates[0], pixelCoordinates[1], transformation.getColor());
            }
        }

        logger.info("Рендеринг завершен для потока {}", Thread.currentThread());
    }

    private void calculateBounds() {
        logger.info("Вычисление границ фрактала ({} итераций)...", BOUNDS_ITERATIONS);

        double x = START_X_POSITION, y = START_Y_POSITION;
        double minX = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;

        for (int i = 0; i < BOUNDS_ITERATIONS; i++) {
            Transformation transformation = getRandomTransformation(random);
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
            if (y < minY) minY = y;
            if (y > maxY) maxY = y;
        }

        double[] bounds = addSpace(minX, minY, maxX, maxY);
        viewMinX = bounds[0];
        viewMinY = bounds[1];
        viewMaxX = bounds[2];
        viewMaxY = bounds[3];

        logger.debug("Найденные границы: minX={}, maxX={}, minY={}, maxY={}",
            minX, maxX, minY, maxY);
        logger.info("Границы с отступами: minX={}, maxX={}, minY={}, maxY={}",
            viewMinX, viewMaxX, viewMinY, viewMaxY);
    }

    private boolean isPointInView(double x, double y) {
        return x > viewMinX && x < viewMaxX && y > viewMinY && y < viewMaxY;
    }

    private int[] getPixelCoordinates(double x, double y, int width, int height) {
        double normalizedX = (x - viewMinX) / (viewMaxX - viewMinX);
        double normalizedY = (viewMaxY - y) / (viewMaxY - viewMinY);

        int nx = (int) Math.floor(normalizedX * width);
        int ny = (int) Math.floor(normalizedY * height);

        nx = Math.max(0, Math.min(width - 1, nx));
        ny = Math.max(0, Math.min(height - 1, ny));

        return new int[]{nx, ny};
    }

    private double[] addSpace(double minX, double minY, double maxX, double maxY) {
        double width = maxX - minX;
        double height = maxY - minY;

        double paddingX = Math.max(width * 0.1, 0.0001);
        double paddingY = Math.max(height * 0.1, 0.0001);

        double viewMinX = minX - paddingX;
        double viewMaxX = maxX + paddingX;
        double viewMinY = minY - paddingY;
        double viewMaxY = maxY + paddingY;

        return new double[]{viewMinX, viewMinY, viewMaxX, viewMaxY};
    }

    private Transformation getRandomTransformation(Random currentRandom) {
        double maxScale = scaleWeights.lastKey();
        double randomScale = currentRandom.nextDouble() * maxScale;
        Map.Entry<Double, Transformation> entry = scaleWeights.ceilingEntry(randomScale);
        return entry.getValue();
    }

    private static TreeMap<Double, Transformation> getScaleWeights(List<Transformation> transformations) {
        logger.info("Генерация шкалы весов для {} преобразований", transformations.size());

        TreeMap<Double, Transformation> scale = new TreeMap<>();
        double total = 0;

        for (Transformation transformation : transformations) {
            double weight = transformation.getWeight();
            total += weight;
            scale.put(total, transformation);
        }

        logger.info("Сумма весов преобразований: {}", total);
        return scale;
    }

    private double[] getStartCoordinates(Random currentRandom) {
        double x = currentRandom.nextDouble() * 2 - 1;
        double y = currentRandom.nextDouble() * 2 - 1;

        return new double[]{x, y};
    }
}
