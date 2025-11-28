package academy;


import java.awt.Color;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import cli.converter.TransformationConverter;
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
import render.transformation.AffineTransformation;
import render.transformation.HeartTransformation;
import render.transformation.HorseshoeTransformation;
import render.transformation.LinearTransformation;
import render.transformation.PolarTransformation;
import render.transformation.SinusoidalTransformation;
import render.transformation.Transformation;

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
        names = {"-i", "--iteration-count"},
        description = "Количество итераций генерации",
        defaultValue = "9211121"
    )
    private int iterationCount;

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
        description = "Конфигурация аффинных преобразований, строка формата <a>,<b>,<c>,<d>,<e>,<f>"
        //TODO подумать либо дефолт сделать, либо не обязательным
    )
    private AffineParams affineParams; //TODO конвертер

    @Option(
        names = {"-f", "--functions"},
        description = "Конфигурация применяемых методов трансформации формата <функция_N>:<вес_функции>,<функция_N>:<вес_функции>"
    )
    private Set<Transformation> transformations = new HashSet<>(); //TODO конвертер сделать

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

            transformations.add(new HeartTransformation(1, Color.RED, new AffineTransformation()));
            transformations.add(new HorseshoeTransformation(1, Color.BLUE, new AffineTransformation()));
            transformations.add(new SinusoidalTransformation(1, Color.YELLOW, new AffineTransformation()));
            transformations.add(new LinearTransformation(1, Color.WHITE, new AffineTransformation()));
            transformations.add(new PolarTransformation(1, Color.MAGENTA, new AffineTransformation()));

            RenderEngine renderEngine = RenderEngine.create(transformations, (long) seed);
            Histogram histogram = renderEngine.render(width, height, iterationCount);

            Path path = Path.of("asd");
            ImageCreator.writeImage(ImageCreator.createImage(histogram), path);

            LogCorrection.applyLogCorrection(histogram);

            ImageCreator.writeImage(ImageCreator.createImage(histogram), output);

            //TODO валидация affine

            return 0;
        } catch (IOException e) {
            logger.fatal(e);
            return 2;
        }
    }

    private void readFromConfig(Path output) throws IOException {
        Config config = JsonReader.readJson(output);
        height = config.getSize().height();
        width = config.getSize().width();
        seed = config.getSeed();
        iterationCount = config.getIterationCount();
        output = config.getOutputPath();
        threadCount = config.getThreads();
        affineParams = config.getAffineParams();
        transformations = config.getTransformations();
    }

    public static void main(String[] args) {
        CommandLine cmd = new CommandLine(new Application());

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }
}
