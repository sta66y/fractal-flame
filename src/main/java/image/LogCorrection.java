package image;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogCorrection {
    private static final Logger logger = LogManager.getLogger(LogCorrection.class);

    public double[][] apply(Histogram histogram, double[][] normalized) {
        logger.info("Подсчет максимального количества попаданий в одну точку");
        int maxHitCount = histogram.getMaxHitCount();
        int size = histogram.getSize();

        double[] normalizedRed = normalized[0];
        double[] normalizedGreen = normalized[1];
        double[] normalizedBlue = normalized[2];

        logger.info("Логарифмическая коррекция...");
        for (int i = 0; i < size; i++) {
            int hitCount = histogram.getHitCount(i);

            if (hitCount > 0) {
                double logFactor = Math.log(1 + hitCount) / Math.log(1 + maxHitCount);

                normalizedRed[i] = normalizedRed[i] * logFactor;
                normalizedGreen[i] = normalizedGreen[i] * logFactor;
                normalizedBlue[i] = normalizedBlue[i] * logFactor;
            }
        }

        return new double[][] {normalizedRed, normalizedGreen, normalizedBlue};
    }
}
