package image;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

public class ImageCreatorTest {

    private final ImageCreator imageCreator = new ImageCreator();

    @Test
    @DisplayName("Должен создавать изображение с корректными размерами")
    void createImage_ShouldCreateImageWithCorrectSize_WhenInputIsValid() {
        int width = 2;
        int height = 2;

        double[][] normalized = {
            {0.0, 0.5, 1.0, 0.25},
            {0.5, 0.25, 0.0, 1.0},
            {1.0, 0.75, 0.5, 0.0}
        };

        BufferedImage image = imageCreator.createImage(width, height, normalized);

        assertEquals(width, image.getWidth());
        assertEquals(height, image.getHeight());
    }

    @Test
    @DisplayName("Должен корректно конвертировать normalized значения в RGB")
    void createImage_ShouldConvertNormalizedValuesToRGBCorrectly_WhenInputIsValid() {
        int width = 1;
        int height = 3;

        double[][] normalized = {
            {0.0, 0.5, 1.0},
            {1.0, 0.5, 0.0},
            {0.5, 1.0, 0.0}
        };

        BufferedImage image = imageCreator.createImage(width, height, normalized);

        checkPixel(image, 0, 0, 0, 255, 128);
        checkPixel(image, 0, 1, 128, 128, 255);
        checkPixel(image, 0, 2, 255, 0, 0);
    }

    private void checkPixel(BufferedImage image, int x, int y, int expectedRed, int expectedGreen, int expectedBlue) {
        int rgb = image.getRGB(x, y);
        int red = (rgb >> 16) & 0xFF;
        int green = (rgb >> 8) & 0xFF;
        int blue = rgb & 0xFF;

        assertEquals(expectedRed, red, "Красный канал не совпадает в пикселе (" + x + "," + y + ")");
        assertEquals(expectedGreen, green, "Зелёный канал не совпадает в пикселе (" + x + "," + y + ")");
        assertEquals(expectedBlue, blue, "Синий канал не совпадает в пикселе (" + x + "," + y + ")");
    }
}
