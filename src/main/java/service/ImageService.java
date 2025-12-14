package service;

import image.ImageCreator;
import image.ImageProcessor;
import image.ImageWriter;
import java.awt.image.BufferedImage;
import java.io.IOException;
import model.AppConfig;
import model.Histogram;

/**
 * Сервис для создания и сохранения изображения из гистограммы. Координирует процесс: гамма-коррекция → создание
 * изображения → запись на диск.
 */
public class ImageService {
    /**
     * Сохраняет гистограмму как изображение на диск.
     *
     * @param histogram исходная гистограмма точек
     * @param config конфигурация с параметрами обработки
     * @throws IOException если ошибка записи файла
     */
    public void save(Histogram histogram, AppConfig config) throws IOException {
        ImageProcessor imageProcessor = new ImageProcessor(config.gamma());
        double[][] corrected = imageProcessor.correctImage(histogram, config.enableGamma());

        ImageCreator imageCreator = new ImageCreator();
        BufferedImage image = imageCreator.createImage(config.width(), config.height(), corrected);

        ImageWriter imageWriter = new ImageWriter();
        imageWriter.writeImage(image, config.outputPath());
    }
}
