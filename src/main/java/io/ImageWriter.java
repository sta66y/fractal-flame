package io;

import image.ImageCreator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;

public class ImageWriter {
    private static final Logger logger = LogManager.getLogger(ImageWriter.class);

    public void writeImage(BufferedImage image, Path path) throws IOException {
        try {
            logger.info("Запись изображения");
            ImageIO.write(image, "png", path.toFile());
        } catch (IOException e) {
            throw new IOException("Не удалось сохранить изображение в файл");
        }
    }
}
