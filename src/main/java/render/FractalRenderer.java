package render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;

/** Рендерер фракталов. Генерирует точки многопоточно через случайные преобразования.*/
public class FractalRenderer {
    private static final Logger logger = LogManager.getLogger(FractalRenderer.class);

    private final TransformationSelector transformationSelector;
    private final ViewMapper viewMapper;
    private final SymmetryTransformer symmetryTransformer;
    private final long seed;

    private static final int WARMUP_ITERATIONS = 1000;
    private static final int LOG_INTERVAL = 1_000_000;

    /**
     * @param transformationSelector источник преобразований
     * @param viewMapper маппер координат
     * @param symmetryTransformer генератор симметрий
     * @param seed базовый seed
     */
    public FractalRenderer(
        TransformationSelector transformationSelector,
        ViewMapper viewMapper,
        SymmetryTransformer symmetryTransformer,
        long seed) {
        this.transformationSelector = transformationSelector;
        this.viewMapper = viewMapper;
        this.symmetryTransformer = symmetryTransformer;
        this.seed = seed;
    }

    /**
     * Создает потоки для рендеринга.
     *
     * @param histogram целевая гистограмма
     * @param iterationsCount всего итераций
     * @param threadsCount потоков
     * @return список потоков (не запущены)
     */
    public List<Thread> createThreads(Histogram histogram, long iterationsCount, int threadsCount) {
        List<Thread> threads = new ArrayList<>(threadsCount);
        for (int i = 0; i < threadsCount; i++) {
            int index = i;
            threads.add(new Thread(() -> {
                Random random = new Random(seed + index);
                double[] start = getStartCoords(random);
                double[] warmed = warmup(start[0], start[1], random);
                long threadIterations = calcIterations(iterationsCount, threadsCount, index);
                render(histogram, threadIterations, warmed[0], warmed[1], random);
            }));
        }
        return threads;
    }

    /** Основной цикл рендеринга для потока. */
    private void render(Histogram histogram, long iterationsCount, double x, double y, Random random) {
        int width = histogram.getWidth();
        int height = histogram.getHeight();
        String threadName = Thread.currentThread().getName();
        logger.info("Старт потока {} ({} итераций)", threadName, iterationsCount);

        long nextLog = LOG_INTERVAL;

        for (long i = 0; i < iterationsCount; i++) {
            Transformation t = transformationSelector.getRandomTransformation(random);
            double[] next = t.apply(x, y);
            x = next[0];
            y = next[1];

            double[][] symPoints = symmetryTransformer.applySymmetry(x, y);
            Color[] symColors = symmetryTransformer.applySymmetry(t.getColor());

            for (int j = 0; j < symPoints.length; j++) {
                double sx = symPoints[j][0];
                double sy = symPoints[j][1];
                if (viewMapper.isPointInView(sx, sy)) {
                    int[] coords = viewMapper.getPixelCoordinates(sx, sy, width, height);
                    histogram.addPoint(coords[0], coords[1], symColors[j]);
                }
            }

            if (i == nextLog) {
                double percent = (i * 100.0) / iterationsCount;
                logger.info("Поток {}: {}/{} ({}%)", threadName, i, iterationsCount, percent);
                nextLog = Math.min(iterationsCount, nextLog + LOG_INTERVAL);
            }
        }

        logger.info("Завершен поток {}", threadName);
    }

    /** Прогрев до аттрактора. */
    private double[] warmup(double x, double y, Random random) {
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            Transformation t = transformationSelector.getRandomTransformation(random);
            double[] next = t.apply(x, y);
            x = next[0];
            y = next[1];
        }
        return new double[] {x, y};
    }

    /** Случайная стартовая точка в [-1, 1]. */
    private double[] getStartCoords(Random random) {
        return new double[] {
            random.nextDouble() * 2 - 1,
            random.nextDouble() * 2 - 1
        };
    }

    /** Распределение итераций по потокам. */
    private long calcIterations(long total, int threads, int index) {
        long base = total / threads;
        long rem = total % threads;
        return base + (index < rem ? 1 : 0);
    }
}
