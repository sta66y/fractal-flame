package render;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class RenderEngine {
    private static final Logger logger = LogManager.getLogger(RenderEngine.class);

    private final List<Transformation> transformations;
    private final Random random;
    private final TreeMap<Double, Transformation> scaleWeights;

    private double VIEW_MIN_X;
    private double VIEW_MIN_Y;
    private double VIEW_MAX_X;
    private double VIEW_MAX_Y;

    private static final int WARMUP_ITERATIONS = 10000;
    private static final int COUNT_ITERATION_FOR_LOG = 100000000;

    private RenderEngine(List<Transformation> transformations, Random random, TreeMap<Double, Transformation> scaleWeights){
        this.transformations = transformations;
        this.random = random;
        this.scaleWeights = scaleWeights;
    };

    public static RenderEngine create(List<Transformation> transformations, long seed) {
        return new RenderEngine(transformations, new Random(seed), getScaleWeights(transformations));
    }

    public Histogram render(int width, int height, long iterationsCount) {
        logger.info("Создание гистограммы");
        Histogram histogram = new Histogram(width, height);

        logger.info("Нахождение границ фрактала");
        findBounds();
        logger.info("Границы: minX = {}, minY = {}, maxX = {}, maxY = {}", VIEW_MIN_X, VIEW_MIN_Y, VIEW_MAX_X, VIEW_MAX_Y);

        double x = 0;
        double y = 0;

        logger.info("Рендер...");
        for (long iteration = -WARMUP_ITERATIONS; iteration < iterationsCount; iteration++) {
            if (iteration % COUNT_ITERATION_FOR_LOG == 0)
                logger.info("Итерация номер {}", iteration);

            Transformation transformation = getRandomTransformation();

            logger.debug("Выбранная трансформация: {}", transformation.getClass());

            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            logger.debug("Преобразованные мировые координаты: x = {}, y = {}", x, y);

            if (iteration >= 0) {
                if (y > VIEW_MIN_Y && y < VIEW_MAX_Y && x > VIEW_MIN_X && x < VIEW_MAX_X) {
                    int[] pixelCoordinates = getPixelCoordinates(x, y, width, height);
                    int nx = pixelCoordinates[0];
                    int ny = pixelCoordinates[1];

                    logger.debug("Преобразованные пиксельные координаты: x = {}, y = {}", nx, ny);

                    histogram.addPoint(nx, ny, transformation.getColor());
                }
            }
        }

        logger.info("Рендер завершен");

        return histogram;
    }

    private void findBounds() {
        double x = 0, y = 0;
        double maxX = Double.MIN_VALUE;
        double minX = Double.MAX_VALUE;
        double maxY = Double.MIN_VALUE;
        double minY = Double.MAX_VALUE;

        for (long iteration = 0; iteration < WARMUP_ITERATIONS; iteration++) {
            Transformation transformation = getRandomTransformation();

            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            minX = Math.min(x, minX);
            maxX = Math.max(x, maxX);
            minY = Math.min(y, minY);
            maxY = Math.max(y, maxY);
        }

        double[] bounds =  addSpace(minX, minY, maxX, maxY);

        VIEW_MIN_X = bounds[0];
        VIEW_MIN_Y = bounds[1];
        VIEW_MAX_X = bounds[2];
        VIEW_MAX_Y = bounds[3];
    }

    private double[] addSpace(double minX, double minY, double maxX, double maxY) {
        double width = maxX - minX;
        double height = maxY - minY;

        double paddingX = width * 0.1;
        double paddingY = height * 0.1;

        double viewMinX = minX - paddingX;
        double viewMaxX = maxX + paddingX;
        double viewMinY = minY - paddingY;
        double viewMaxY = maxY + paddingY;

        return new double[]{viewMinX, viewMinY, viewMaxX, viewMaxY};
    }

    private int[] getPixelCoordinates(double x, double y, int width, int height) {
        double normalizedX = (x - VIEW_MIN_X) / (VIEW_MAX_X - VIEW_MIN_X);
        double normalizedY = 1 - (y - VIEW_MIN_Y) / (VIEW_MAX_Y - VIEW_MIN_Y);

        int nx = (int) (normalizedX * (width - 1));
        int ny = (int) (normalizedY * (height - 1));

        nx = Math.max(0, Math.min(width - 1, nx));
        ny = Math.max(0, Math.min(height - 1, ny));

        return new int[]{nx, ny};
    }

    private double[] getStartCoordinates() {
        double x = random.nextDouble() * 2 - 1;
        double y = random.nextDouble() * 2 - 1;

        return new double[]{x, y};
    }

    private Transformation getRandomTransformation() {
        double maxScale = scaleWeights.lastKey();
        double randomScale = random.nextDouble() * maxScale;

        Map.Entry<Double, Transformation> entry = scaleWeights.ceilingEntry(randomScale);

        return entry.getValue();
    }
    private static TreeMap<Double, Transformation> getScaleWeights(List<Transformation> transformations) {
        logger.info("Генерация шкалы весов трансформаций");
        TreeMap<Double, Transformation> scale = new TreeMap<>();
        double total = 0;
        for (Transformation transformation : transformations) {
            total += transformation.getWeight();
            scale.put(total, transformation);
            logger.debug("Порог для трансформации {}: {}", transformation.getClass(), total);
        }

        logger.debug("Сумма весов: {}", total);


        return scale;
    }
}
