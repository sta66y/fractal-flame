package render;

import model.AppConfig;
import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.util.List;
import java.util.Random;

public class RenderEngine {
    private static final Logger logger = LogManager.getLogger(RenderEngine.class);

    private final long seed;
    private final TransformationSelector transformationSelector;

    public RenderEngine(List<Transformation> transformations, AppConfig config) {
        this.seed = config.seed();
        transformationSelector = new TransformationSelector(transformations);
    }

    public Histogram render(AppConfig config) throws InterruptedException {
        logger.info("Начало рендеринга: {}x{}, {} итераций, {} потоков", config.width(),
            config.height(), config.iterationCount(), config.threadCount());

        BoundsCalculator boundsCalculator = new BoundsCalculator(
            transformationSelector,
            new Random(seed)
        );

        double[] bounds = boundsCalculator.calculateBounds();

        ViewMapper viewMapper = new ViewMapper(bounds[0], bounds[1], bounds[2], bounds[3]);
        FractalRenderer fractalRenderer = new FractalRenderer(transformationSelector, viewMapper, seed);

        Histogram histogram = new Histogram(config.width(), config.height());

        List<Thread> threads = fractalRenderer.createThreads(histogram, config.iterationCount(), config.threadCount());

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
