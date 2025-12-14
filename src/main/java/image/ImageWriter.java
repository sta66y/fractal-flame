package image;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Сохраняет BufferedImage в PNG файл. */
public class ImageWriter {
    private static final Logger logger = LogManager.getLogger(ImageWriter.class);

    public void writeImage(BufferedImage image, Path path) throws IOException {
        logger.info("Запись изображения в {}...", path);
        try {
            ImageIO.write(image, "png", path.toFile());
        } catch (IOException e) {
            throw new IOException("Не удалось сохранить изображение в файл");
        }
    }
}
