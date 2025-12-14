package render;

import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;

/** Вычисляет границы фрактала для определения области видимости. Добавляет отступы для лучшего отображения. */
public class BoundsCalculator {
    private static final Logger logger = LogManager.getLogger(BoundsCalculator.class);

    private final TransformationSelector transformationSelector;
    private final Random random;
    private final SymmetryTransformer symmetryTransformer;

    private static final double PADDING_PERCENT = 0.05;
    private static final double MIN_VALUE = 0.05;
    private static final int BOUNDS_ITERATIONS = 10000;

    public BoundsCalculator(
            TransformationSelector transformationSelector, Random random, SymmetryTransformer symmetryTransformer) {
        this.transformationSelector = transformationSelector;
        this.random = random;
        this.symmetryTransformer = symmetryTransformer;
    }

    double[] calculateBounds() {
        logger.info(
                "Вычисление границ фрактала ({} итераций, симметрия уровня {})...",
                BOUNDS_ITERATIONS,
                symmetryTransformer.getSymmetryLevel());

        double x = random.nextDouble();
        double y = random.nextDouble();

        double minX = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;

        for (int i = 0; i < BOUNDS_ITERATIONS; i++) {
            Transformation transformation = transformationSelector.getRandomTransformation(random);
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            double[][] symmetricPoints = symmetryTransformer.applySymmetry(x, y);
            for (double[] point : symmetricPoints) {
                double symX = point[0];
                double symY = point[1];

                if (symX < minX) minX = symX;
                if (symX > maxX) maxX = symX;
                if (symY < minY) minY = symY;
                if (symY > maxY) maxY = symY;
            }
        }

        return addSpace(minX, minY, maxX, maxY);
    }

    private double[] addSpace(double minX, double minY, double maxX, double maxY) {
        logger.info("Добавление отступов...");

        double width = maxX - minX;
        double height = maxY - minY;

        double paddingX = Math.max(width * PADDING_PERCENT, MIN_VALUE);
        double paddingY = Math.max(height * PADDING_PERCENT, MIN_VALUE);

        double viewMinX = minX - paddingX;
        double viewMaxX = maxX + paddingX;
        double viewMinY = minY - paddingY;
        double viewMaxY = maxY + paddingY;

        return new double[] {viewMinX, viewMinY, viewMaxX, viewMaxY};
    }
}
