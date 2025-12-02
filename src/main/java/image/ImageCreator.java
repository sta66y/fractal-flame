package image;

import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.awt.image.BufferedImage;

public class ImageCreator {
    private static final Logger logger = LogManager.getLogger(ImageCreator.class);

    public BufferedImage createImage(Histogram histogram) {
        int height = histogram.getHeight();
        int weight = histogram.getWidth();
        BufferedImage image = new BufferedImage(weight, height, BufferedImage.TYPE_INT_RGB);

        logger.info("Создание изображения");
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < weight; x++) {
                int index = y * weight + x;

                int red = (int) histogram.getRedSum(index);
                int green = (int) histogram.getGreenSum(index);
                int blue = (int) histogram.getBlueSum(index);

                int rgb = (red << 16) | (green << 8) | blue;

                image.setRGB(x, y, rgb);
            }
        }

        return image;
    }
}
