package image;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.awt.image.BufferedImage;

public class ImageCreator {
    private static final Logger logger = LogManager.getLogger(ImageCreator.class);

    public BufferedImage createImage(int width, int height, double[][] normalized) {
        double[] normalizedRed = normalized[0];
        double[] normalizedGreen = normalized[1];
        double[] normalizedBlue = normalized[2];

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        logger.info("Создание изображения");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int index = y * width + x;

                // 1. Масштабирование к 0-255
                double redDouble = normalizedRed[index] * 255.0;
                double greenDouble = normalizedGreen[index] * 255.0;
                double blueDouble = normalizedBlue[index] * 255.0;

                // 2. Приведение к int
                int red = (int) Math.round(redDouble);
                int green = (int) Math.round(greenDouble);
                int blue = (int) Math.round(blueDouble);

                // 3. Ограничение 0-255
                red = clamp(red, 0, 255);
                green = clamp(green, 0, 255);
                blue = clamp(blue, 0, 255);

                // 4. Проверка на спецзначения (на всякий случай)
                if (Double.isNaN(normalizedRed[index]) ||
                    Double.isInfinite(normalizedRed[index])) {
                    red = 0;
                }
                // аналогично для green, blue

                int rgb = (red << 16) | (green << 8) | blue;
                image.setRGB(x, y, rgb);
            }
        }

        logger.info("Изображение создано");
        return image;
    }

    private int clamp(int value, int min, int max) {
        if (value < min) return min;
        if (value > max) return max;
        return value;
    }
}
