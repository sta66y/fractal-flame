package image;

import java.util.concurrent.atomic.AtomicLongArray;
import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Нормализует цветовые каналы гистограммы в диапазон [0, 1]. */
public class Normalizer {
    private static final Logger logger = LogManager.getLogger(Normalizer.class);

    public double[][] normalize(Histogram histogram) {
        int size = histogram.getSize();

        AtomicLongArray red = histogram.getRedSum();
        AtomicLongArray green = histogram.getGreenSum();
        AtomicLongArray blue = histogram.getBlueSum();

        double[] normalizedRed = new double[size];
        double[] normalizedGreen = new double[size];
        double[] normalizedBlue = new double[size];

        logger.info("Применение нормализации...");

        long maxColor = histogram.getMaxColor();
        if (maxColor == 0) maxColor = 1;

        for (int i = 0; i < size; i++) {
            normalizedRed[i] = (double) red.get(i) / maxColor;
            normalizedGreen[i] = (double) green.get(i) / maxColor;
            normalizedBlue[i] = (double) blue.get(i) / maxColor;
        }

        return new double[][] {normalizedRed, normalizedGreen, normalizedBlue};
    }
}
