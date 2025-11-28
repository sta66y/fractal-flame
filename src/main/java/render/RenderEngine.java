package render;

import io.JsonReader;
import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

public class RenderEngine {
    private static final Logger logger = LogManager.getLogger(RenderEngine.class);

    private final Set<Transformation> transformations;
    private final Random random;
    private final TreeMap<Double, Transformation> scaleWeights;

    private final double VIEW_MIN_X = -1;
    private final double VIEW_MIN_Y = -1;
    private final double VIEW_MAX_X = 1;
    private final double VIEW_MAX_Y = 1;

    private RenderEngine(Set<Transformation> transformations, Random random, TreeMap<Double, Transformation> scaleWeights){
        this.transformations = transformations;
        this.random = new Random();
        this.scaleWeights = scaleWeights;
    };

    public static RenderEngine create(Set<Transformation> transformations, long seed) {
        return new RenderEngine(transformations, new Random(seed), getScaleWeights(transformations));
    }

    public Histogram render(int width, int height, int iterationsCount) {
        logger.info("Создание гистограммы");
        Histogram histogram = new Histogram(width, height);

        logger.info("Поиск стартовых координат");
        double[] startPoint = getStartCoordinates();
        double y = startPoint[0];
        double x = startPoint[1];

        logger.info("Рендер...");
        for (int iteration = -20; iteration < iterationsCount; iteration++) {
            Transformation transformation = getRandomTransformation(this.transformations, this.scaleWeights);

            double[] nextPoint = transformation.apply(y, x);
            y = nextPoint[0];
            x = nextPoint[1];

            if (iteration >= 0) {
                if (y > VIEW_MIN_Y && y < VIEW_MAX_Y && x > VIEW_MIN_X && x < VIEW_MAX_X) {
                    int[] pixelCoordinates = getPixelCoordinates(y, x, width, height);
                    int ny = pixelCoordinates[0];
                    int nx = pixelCoordinates[1];

                    histogram.addPoint(ny, nx, transformation.getColor());
                }
            }
        }

        logger.info("Рендер завершен");

        return histogram;
    }

    private int[] getPixelCoordinates(double y, double x, int width, int height) {
        int nx = (int) ((x - VIEW_MIN_X) / (VIEW_MAX_X - VIEW_MIN_X) * (width - 1));
        int ny = (int) ((y - VIEW_MIN_Y) / (VIEW_MAX_Y - VIEW_MIN_Y) * (height - 1));

        return new int[]{ny, nx};
    }

    private double[] getStartCoordinates() {
        double y = random.nextDouble() * 2 - 1;
        double x = random.nextDouble() * 2 - 1;

        return new double[]{y, x};
    }

    private Transformation getRandomTransformation(Set<Transformation> transformations,
                                                   TreeMap<Double, Transformation> scaleWeights) {
        double maxScale = scaleWeights.lastKey();
        double randomScale = random.nextDouble() * maxScale;

        Map.Entry<Double, Transformation> entry = scaleWeights.ceilingEntry(randomScale);

        return entry.getValue();

    }
    private static TreeMap<Double, Transformation> getScaleWeights(Set<Transformation> transformations) {
        logger.info("Генерация шкалы весов трансформаций");
        TreeMap<Double, Transformation> scale = new TreeMap<>();
        double total = 0;
        for (Transformation transformation : transformations) {
            total += transformation.getWeight();
            scale.put(total, transformation);
        }

        return scale;
    }


}
