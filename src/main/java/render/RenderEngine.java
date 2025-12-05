package render;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.util.List;
import java.util.Random;

public class RenderEngine {
    private static final Logger logger = LogManager.getLogger(RenderEngine.class);

    private final List<Transformation> transformations;
    private final long seed;
    private final TransformationSelector transformationSelector;
    private final BoundsCalculator boundsCalculator;

    public RenderEngine(List<Transformation> transformations, long seed) {
        this.transformations = transformations;
        this.seed = seed;
        transformationSelector = new TransformationSelector(transformations);
        boundsCalculator = new BoundsCalculator(transformationSelector, new Random(seed));
    }

    public Histogram render(int width, int height, long iterationsCount, int threadsCount) throws InterruptedException {
        logger.info("Начало рендеринга: {}x{}, {} итераций, {} потоков", width, height, iterationsCount, threadsCount);

        double[] bounds = boundsCalculator.calculateBounds();

        ViewMapper viewMapper = new ViewMapper(bounds[0], bounds[1], bounds[2], bounds[3]);
        FractalRenderer fractalRenderer = new FractalRenderer(transformationSelector, viewMapper, seed);

        Histogram histogram = new Histogram(width, height);

        List<Thread> threads = fractalRenderer.createThreads(histogram, iterationsCount, threadsCount);

        startThreads(threads);
        joinThreads(threads);

        return histogram;
    }

    private void startThreads(List<Thread> threads) {
        threads.forEach(Thread::start);
    }

    private void joinThreads(List<Thread> threads) throws InterruptedException {
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
