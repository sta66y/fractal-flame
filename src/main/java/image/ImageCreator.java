package image;

import java.awt.image.BufferedImage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Создает BufferedImage из нормализованных цветовых каналов. */
public class ImageCreator {
    private static final Logger logger = LogManager.getLogger(ImageCreator.class);

    public BufferedImage createImage(int width, int height, double[][] normalized) {
        double[] normalizedRed = normalized[0];
        double[] normalizedGreen = normalized[1];
        double[] normalizedBlue = normalized[2];

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        logger.info("Создание изображения...");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int index = y * width + x;

                double redDouble = normalizedRed[index] * 255.0;
                double greenDouble = normalizedGreen[index] * 255.0;
                double blueDouble = normalizedBlue[index] * 255.0;

                int red = (int) Math.round(redDouble);
                int green = (int) Math.round(greenDouble);
                int blue = (int) Math.round(blueDouble);

                red = Math.clamp(red, 0, 255);
                green = Math.clamp(green, 0, 255);
                blue = Math.clamp(blue, 0, 255);

                int rgb = (red << 16) | (green << 8) | blue;
                image.setRGB(x, y, rgb);
            }
        }

        return image;
    }
}
