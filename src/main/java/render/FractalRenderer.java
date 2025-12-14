package render;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FractalRenderer {
    private static final Logger logger = LogManager.getLogger(FractalRenderer.class);

    private final TransformationSelector transformationSelector;
    private final ViewMapper viewMapper;
    private final SymmetryTransformer symmetryTransformer;
    private final long seed;

    private static final int WARMUP_ITERATIONS = 1000;
    private static final int LOG_INTERVAL = 1_000_000;

    public FractalRenderer(TransformationSelector transformationSelector,
                           ViewMapper viewMapper,
                           SymmetryTransformer symmetryTransformer,
                           long seed) {
        this.transformationSelector = transformationSelector;
        this.viewMapper = viewMapper;
        this.symmetryTransformer = symmetryTransformer;
        this.seed = seed;
    }

    List<Thread> createThreads(Histogram histogram, long iterationsCount, int threadsCount) {
        List<Thread> threads = new ArrayList<>(threadsCount);
        for (int i = 0; i < threadsCount; i++) {
            int finalI = i;
            threads.add(new Thread(() -> {
                Random random = new Random(seed + finalI);

                double[] startPoint = getStartCoordinates(random);
                double[] warmedPoint = warmup(startPoint[0], startPoint[1], random);

                long iterationsCountForThread = getIterationsCountForEachThread(iterationsCount, threadsCount, finalI);

                render(histogram, iterationsCountForThread, warmedPoint[0], warmedPoint[1], random);
            }));
        }
        return threads;
    }

    private void render(Histogram histogram, long iterationsCount, double x, double y, Random random) {
        int width = histogram.getWidth();
        int height = histogram.getHeight();

        String threadName = Thread.currentThread().getName();
        logger.info("Рендеринг начат для потока {} ({} итераций)",
            threadName, iterationsCount);

        long nextLogPoint = LOG_INTERVAL;

        for (long iteration = 0; iteration < iterationsCount; iteration++) {
            Transformation transformation = transformationSelector.getRandomTransformation(random);
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            double[][] symmetricPoints = symmetryTransformer.applySymmetry(x, y);
            Color[] symmetricColors = symmetryTransformer.applySymmetry(transformation.getColor());

            for (int i = 0; i < symmetricPoints.length; i++) {
                double symX = symmetricPoints[i][0];
                double symY = symmetricPoints[i][1];
                Color symColor = symmetricColors[i];

                if (viewMapper.isPointInView(symX, symY)) {
                    int[] pixelCoordinates = viewMapper.getPixelCoordinates(symX, symY, width, height);
                    histogram.addPoint(pixelCoordinates[0], pixelCoordinates[1], symColor);
                }
            }

            if (iteration == nextLogPoint) {
                double percent = (iteration * 100.0) / iterationsCount;
                logger.info("Поток {}: выполнено {}/{} итераций ({}%)",
                    threadName, iteration, iterationsCount, percent);

                nextLogPoint = Math.min(iterationsCount, nextLogPoint + LOG_INTERVAL);
            }
        }

        logger.info("Рендеринг завершен для потока {}", Thread.currentThread().getName());
    }

    private double[] warmup(double x, double y, Random random) {
        logger.info("Прогрев ({} итераций)...", WARMUP_ITERATIONS);
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            Transformation transformation = transformationSelector.getRandomTransformation(random);
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];
        }

        return new double[]{x, y};
    }

    private double[] getStartCoordinates(Random random) {
        double x = random.nextDouble() * 2 - 1;
        double y = random.nextDouble() * 2 - 1;

        return new double[]{x, y};
    }

    private long getIterationsCountForEachThread(long total, int threads, int index) {
        long base = total / threads;
        long remainder = total % threads;
        return base + (index < remainder ? 1 : 0);
    }
}
