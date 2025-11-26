package academy;


import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import render.function.Function;

@Command(name = "Генератор фрактального пламени", version = "1.0", mixinStandardHelpOptions = true)
public class Application implements Callable<Integer> {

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
        defaultValue = "2500"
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
    private String affineParams;

    @Option(
        names = {"-f", "--functions"},
        description = "Конфигурация применяемых методов трансформации формата <функция_N>:<вес_функции>,<функция_N>:<вес_функции>",
        required = true
    )
    private List<Function> functions; //TODO конвертер сделать

    @Option(
        names = {"--config"},
        description = "Относительный путь до файла конфигурации"
    )
    private Path configPath;


    @Override
    public Integer call() throws Exception {
        return 0;
    }

    public static void main(String[] args) {
        CommandLine cmd = new CommandLine(new Application());

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }
}
