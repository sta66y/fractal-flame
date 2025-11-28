package image;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogCorrection {
    private static final Logger logger = LogManager.getLogger(LogCorrection.class);

    public static void applyLogCorrection(Histogram histogram) {
        logger.info("Подсчет максимального количества попаданий в одну точку");
        int maxHitCount = histogram.getMaxHitCount();
        int size = histogram.getSize();

        logger.info("Логарифмическая коррекция...");
        for (int i = 0; i < size; i++) {
            int hitCount = histogram.getHitCount(i);

            if (hitCount > 0) {
                long avgRed = histogram.getRedSum(i) / hitCount;
                long avgGreen = histogram.getGreenSum(i) / hitCount;
                long avgBlue = histogram.getBlueSum(i) / hitCount;

                double brightness = Math.log(1 + hitCount) / Math.log(1 + maxHitCount);

                histogram.setRedSum(i, (long) (avgRed * brightness));
                histogram.setGreenSum(i, (long) (avgGreen * brightness));
                histogram.setBlueSum(i, (long) (avgBlue * brightness));
            }
        }
    }
}
