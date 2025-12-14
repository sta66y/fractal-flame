package image;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Применяет логарифмическую коррекцию к нормализованным цветовым каналам.
 * Усиливает видимость редких точек фрактала.
 */
public class LogCorrection {
    private static final Logger logger = LogManager.getLogger(LogCorrection.class);

    public double[][] apply(Histogram histogram, double[][] normalized) {
        int size = histogram.getSize();
        int maxHitCount = histogram.getMaxHitCount();

        double[] inR = normalized[0];
        double[] inG = normalized[1];
        double[] inB = normalized[2];

        double[] outR = new double[size];
        double[] outG = new double[size];
        double[] outB = new double[size];

        logger.info("Применение логарифмической коррекции...");

        double logDenominator = Math.log(1.0 + maxHitCount);

        for (int i = 0; i < size; i++) {
            int hitCount = histogram.getHitCount(i);

            if (hitCount > 0) {
                double logFactor = Math.log(1.0 + hitCount) / logDenominator;
                outR[i] = inR[i] * logFactor;
                outG[i] = inG[i] * logFactor;
                outB[i] = inB[i] * logFactor;
            } else {
                outR[i] = 0.0;
                outG[i] = 0.0;
                outB[i] = 0.0;
            }
        }

        return new double[][] {outR, outG, outB};
    }
}
