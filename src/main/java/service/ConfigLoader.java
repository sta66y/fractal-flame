package service;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import model.AffineParams;
import model.AppConfig;
import model.Config;
import model.TransformationConfig;
import model.TransformationType;
import reader.JsonReader;

/**
 * Загрузчик конфигурации. Объединяет параметры из JSON-файла и CLI аргументов. CLI аргументы имеют приоритет над
 * значениями из файла.
 */
public class ConfigLoader {

    /**
     * Создает финальную конфигурацию, объединяя параметры из JSON-файла и CLI.
     *
     * @param configPath путь к JSON-конфигу (может быть null)
     * @param width ширина из CLI
     * @param height высота из CLI
     * @param seed seed из CLI
     * @param iterationCount итерации из CLI
     * @param output путь вывода из CLI
     * @param threads потоки из CLI
     * @param affineParams аффинные параметры из CLI
     * @param transformationConfigs конфигурации преобразований из CLI
     * @param gamma гамма из CLI
     * @param customColors кастомные цвета из CLI
     * @param enableGamma флаг гамма-коррекции из CLI
     * @param symmetryLevel уровень симметрии из CLI
     * @return объединенная и валидированная конфигурация
     * @throws Exception если ошибка чтения файла или валидации
     */
    public static AppConfig mergeWithCli(
            Path configPath,
            int width,
            int height,
            long seed,
            long iterationCount,
            Path output,
            int threads,
            List<AffineParams> affineParams,
            List<TransformationConfig> transformationConfigs,
            double gamma,
            Map<TransformationType, String> customColors,
            boolean enableGamma,
            int symmetryLevel)
            throws Exception {

        Config jsonConfig = null;
        if (configPath != null) {
            jsonConfig = JsonReader.readJson(configPath);
        }

        AppConfig config;

        if (jsonConfig != null) {
            config = new AppConfig(
                    jsonConfig.getSize() != null ? jsonConfig.getSize().width() : width,
                    jsonConfig.getSize() != null ? jsonConfig.getSize().height() : height,
                    jsonConfig.getSeed() != null ? jsonConfig.getSeed() : seed,
                    jsonConfig.getIterationCount() != null ? jsonConfig.getIterationCount() : iterationCount,
                    jsonConfig.getOutputPath() != null ? jsonConfig.getOutputPath() : output,
                    jsonConfig.getThreads() != null ? jsonConfig.getThreads() : threads,
                    jsonConfig.getAffineParams() != null ? jsonConfig.getAffineParams() : affineParams,
                    jsonConfig.getTransformations() != null ? jsonConfig.getTransformations() : transformationConfigs,
                    jsonConfig.getGamma() != null ? jsonConfig.getGamma() : gamma,
                    jsonConfig.getCustomColors() != null ? jsonConfig.getCustomColors() : customColors,
                    jsonConfig.isGammaCorrectionEnabled() != null ? jsonConfig.isGammaCorrectionEnabled() : enableGamma,
                    jsonConfig.getSymmetryLevel() != null ? jsonConfig.getSymmetryLevel() : symmetryLevel);
        } else {
            config = new AppConfig(
                    width, height,
                    seed, iterationCount,
                    output, threads,
                    affineParams, transformationConfigs,
                    gamma, customColors,
                    enableGamma, symmetryLevel);
        }

        InputValidator.validate(config);
        return config;
    }
}
