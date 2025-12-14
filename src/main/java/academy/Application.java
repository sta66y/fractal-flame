package academy;

import cli.converter.AffineParamsConverter;
import cli.converter.TransformationConfigConverter;
import cli.converter.TransformationTypeConverter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import model.AffineParams;
import model.AppConfig;
import model.Histogram;
import model.TransformationConfig;
import model.TransformationType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import render.RenderEngine;
import render.transformation.Transformation;
import render.transformation.TransformationFactory;
import service.ColorPalette;
import service.ConfigLoader;
import service.ImageService;

@Command(name = "Генератор фрактального пламени", version = "1.0", mixinStandardHelpOptions = true)
public class Application implements Callable<Integer> {

    private static final Logger logger = LogManager.getLogger(Application.class);

    @Option(
            names = {"-w", "--width"},
            description = "Ширина изображения в px",
            defaultValue = "1920")
    private int width;

    @Option(
            names = {"-h", "--height"},
            description = "Высота изображения в px",
            defaultValue = "1080")
    private int height;

    @Option(
            names = {"--seed"},
            description = "Начальное значение генератора",
            defaultValue = "5")
    private long seed;

    @Option(
            names = {"-i", "-n", "--iteration-count"},
            description = "Количество итераций генерации",
            defaultValue = "2500")
    private long iterationCount;

    @Option(
            names = {"-o", "--output-path"},
            description = "Относительный путь до файла, в который нужно записать изображение в формате PNG",
            defaultValue = "result.png")
    private Path output;

    @Option(
            names = {"-t", "--threads"},
            description = "Количество потоков",
            defaultValue = "1")
    private int threadCount;

    @Option(
            names = {"-ap", "--affine-params"},
            description =
                    "Конфигурация аффинных преобразований, строка формата <a>,<b>,<c>,<d>,<e>,<f>/<a>,<b>,<c>,<d>,<e>,<f>..."
                            + "Если указать только 6 параметров - применятся для каждой функции.",
            converter = AffineParamsConverter.class)
    private List<AffineParams> affineParams;

    @Option(
            names = {"-f", "--functions"},
            description =
                    "Конфигурация применяемых методов трансформации формата <функция_N>:<вес_функции>,<функция_N>:<вес_функции>",
            converter = TransformationConfigConverter.class)
    private List<TransformationConfig> transformationConfigs;

    @Option(
            names = {"--config"},
            description = "Относительный путь до файла конфигурации")
    private Path configPath;

    @Option(
            names = {"-g", "--gamma-correction"},
            description = "Гамма",
            defaultValue = "2.2")
    private double gamma;

    @Option(
            names = {"--enable-gamma"},
            description = "Включить гамма-коррекцию",
            defaultValue = "false")
    private boolean enableGamma;

    @Option(
            names = {"--colors"},
            description =
                    "Цвета для функций в формате трансформация=HEX,трансформация=HEX (пример: heart=#FFFFFF,polar=#FF0000). Дефолт - рандом",
            split = ",",
            mapFallbackValue = "",
            converter = TransformationTypeConverter.class)
    private Map<TransformationType, String> customColors;

    @Option(
            names = {"-s", "--symmetry-level "},
            description = "Уровень симметрии",
            defaultValue = "1")
    private int symmetryLevel;

    @Override
    public Integer call() {
        try {
            AppConfig config = ConfigLoader.mergeWithCli(
                    configPath,
                    width,
                    height,
                    seed,
                    iterationCount,
                    output,
                    threadCount,
                    affineParams,
                    transformationConfigs,
                    gamma,
                    customColors,
                    enableGamma,
                    symmetryLevel);

            ColorPalette colorPalette = new ColorPalette(config);
            List<Transformation> transformations = TransformationFactory.build(config, colorPalette);

            RenderEngine renderEngine = new RenderEngine(transformations, config);
            Histogram histogram = renderEngine.render(config);

            new ImageService().save(histogram, config);

            return 0;
        } catch (IOException e) {
            logger.fatal(e);
            return 2;
        } catch (Exception e) {
            logger.fatal(e);
            return 1;
        }
    }

    public static void main(String[] args) {
        CommandLine cmd = new CommandLine(new Application());

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }
}
