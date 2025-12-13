package service;

import image.ImageCreator;
import image.ImageProcessor;
import image.ImageWriter;
import model.AppConfig;
import model.Histogram;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ImageService {
    public void save(Histogram histogram, AppConfig config, double gamma) throws IOException {
        ImageProcessor imageProcessor = new ImageProcessor(gamma);
        double[][] corrected = imageProcessor.correctImage(histogram);

        ImageCreator imageCreator = new ImageCreator();
        ImageWriter imageWriter = new ImageWriter();

        BufferedImage image = imageCreator.createImage(config.width(), config.height(), corrected);

        imageWriter.writeImage(image, config.outputPath());
    }
}
