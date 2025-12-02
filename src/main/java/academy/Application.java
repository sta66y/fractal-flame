package academy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import cli.converter.AffineParamsConverter;
import image.ImageCreator;
import image.LogCorrection;
import io.ImageWriter;
import model.AffineParams;
import model.Config;
import model.Histogram;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import io.JsonReader;
import render.RenderEngine;
import render.transformation.Transformation;
import render.transformation.TransformationFactory;

@Command(name = "Генератор фрактального пламени", version = "1.0", mixinStandardHelpOptions = true)
public class Application implements Callable<Integer> {

    private final static Logger logger = LogManager.getLogger(Application.class);

    @Option(
        names = {"-w", "--width"},
        description = "Ширина изображения в px",
        defaultValue = "1920"
    )
    private int width;

    @Option(
        names = {"-h", "--height"},
        description = "Высота изображения в px",
        defaultValue = "1080"
    )
    private int height;

    @Option(
        names = {"--seed"},
        description = "Начальное значение генератора",
        defaultValue = "5.1234"
    )
    private double seed;

    @Option(
        names = {"-i", "-n", "--iteration-count"},
        description = "Количество итераций генерации",
        defaultValue = "9211121"
    )
    private long iterationCount;

    @Option(
        names = {"-o", "--output-path"},
        description = "Относительный путь до файла, в который нужно записать изображение в формате PNG",
        defaultValue = "result.png"
    )
    private Path output;

    @Option(
        names = {"-t", "--threads"},
        description = "Количество потоков",
        defaultValue = "1"
    )
    private int threadCount;

    @Option(
        names = {"-ap", "--affine-params"},
        description = "Конфигурация аффинных преобразований, строка формата <a>,<b>,<c>,<d>,<e>,<f>",
        converter = AffineParamsConverter.class
    )
    private AffineParams affineParams;

    @Option(
        names = {"-f", "--functions"},
        description = "Конфигурация применяемых методов трансформации формата <функция_N>:<вес_функции>,<функция_N>:<вес_функции>",
        split = ","
    )
    private List<String> transformationStrings;
    private List<Transformation> transformations;

    @Option(
        names = {"--config"},
        description = "Относительный путь до файла конфигурации"
    )
    private Path configPath;


    @Override
    public Integer call() {
        try {
            if (configPath != null) {
                readFromConfig(output);
            }

            transformations = setTransformations();

            showConfiguration();

            RenderEngine renderEngine = RenderEngine.create(transformations, (long) seed);
            Histogram histogram = renderEngine.render(width, height, iterationCount);

            Path path = Path.of("asd");
            ImageCreator imageCreator = new ImageCreator();
            ImageWriter imageWriter = new ImageWriter();

            imageWriter.writeImage(imageCreator.createImage(histogram), path);


            LogCorrection.applyLogCorrection(histogram);

            imageWriter.writeImage(imageCreator.createImage(histogram), output);


            return 0;
        } catch (IOException e) {
            logger.fatal(e);
            return 2;
        }
    }

    private List<Transformation> setTransformations() throws IOException {
        logger.info("Преобразование трансформаций");
        List<Transformation> transformations = new ArrayList<>();
        for (String s : transformationStrings) {
            String[] parts = s.split(":");
            String name = parts[0];
            double weight = Double.parseDouble(parts[1]);

            transformations.add(TransformationFactory.createTransformation(name, weight, affineParams));
        }

        if (transformations.isEmpty())
            throw new IOException("Не выбраны трансформации");

        return transformations;
    }

    private void showConfiguration() {
        logger.info("Выбранная конфигурация:");
        logger.info("Размеры изображения: {} на {}", width, height);
        logger.info("Ключ генерации: {}", seed);
        logger.info("Количество итераций: {}", iterationCount);
        logger.info("Путь для сохранения изображения: {}", output);
        logger.info("Количество потоков: {}", threadCount);

        if (affineParams == null) logger.info("Аффинные параметры будут выбираться рандомно");
        else logger.info("Аффинные параметры: {}", affineParams);

        logger.info("Трансформации: ");
        transformations.forEach(t -> logger.info("{} : {} : {}", t.getClass(), t.getWeight(), t.getColor()));
    }

    private void readFromConfig(Path output) throws IOException {
        logger.info("Чтение конфигурации из {}", configPath);
        Config config = JsonReader.readJson(output);
        height = config.getSize().height();
        width = config.getSize().width();
        seed = config.getSeed();
        iterationCount = config.getIterationCount();
        output = config.getOutputPath();
        threadCount = config.getThreads();
        affineParams = config.getAffineParams();
        //transformations = config.getTransformations();//TODO
    }

    public static void main(String[] args) {
        CommandLine cmd = new CommandLine(new Application());

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }
}
