package render;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;
import java.util.Random;

public class BoundsCalculator {
    private static final Logger logger = LogManager.getLogger(BoundsCalculator.class);

    private final TransformationSelector transformationSelector;
    private final Random random;

    private static final double START_X_POSITION = 0;
    private static final double START_Y_POSITION = 0;
    private static final double PADDING_PERCENT = 0.05;

    private static final int BOUNDS_ITERATIONS = 10000;

    public BoundsCalculator(TransformationSelector transformationSelector, Random random) {
        this.transformationSelector = transformationSelector;
        this.random = random;
    }

    private double[] addSpace(double minX, double minY, double maxX, double maxY) {
        double width = maxX - minX;
        double height = maxY - minY;

        double paddingX = Math.max(width * PADDING_PERCENT, 0.0001);
        double paddingY = Math.max(height * PADDING_PERCENT, 0.0001);

        double viewMinX = minX - paddingX;
        double viewMaxX = maxX + paddingX;
        double viewMinY = minY - paddingY;
        double viewMaxY = maxY + paddingY;

        return new double[]{viewMinX, viewMinY, viewMaxX, viewMaxY};
    }

    double[] calculateBounds() {
        logger.info("Вычисление границ фрактала ({} итераций)...", BOUNDS_ITERATIONS);

        double x = START_X_POSITION, y = START_Y_POSITION;
        double minX = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;

        for (int i = 0; i < BOUNDS_ITERATIONS; i++) {
            Transformation transformation = transformationSelector.getRandomTransformation(random); //TODO подумать
            double[] nextPoint = transformation.apply(x, y);
            x = nextPoint[0];
            y = nextPoint[1];

            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
            if (y < minY) minY = y;
            if (y > maxY) maxY = y;
        }

        return addSpace(minX, minY, maxX, maxY);
    }

}
