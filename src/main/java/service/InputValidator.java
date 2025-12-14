package service;

import model.AppConfig;

/**
 * Валидатор входных параметров конфигурации.
 * Проверяет корректность значений перед началом рендеринга.
 */
public class InputValidator {

    /**
     * Проверяет все параметры конфигурации на корректность.
     *
     * @param config конфигурация для валидации
     * @throws IllegalArgumentException если какой-либо параметр некорректен
     */
    public static void validate(AppConfig config) {
        if (config.width() <= 0 || config.height() <= 0)
            throw new IllegalArgumentException("Некорректный размер изображения");

        if (config.iterationCount() <= 0)
            throw new IllegalArgumentException("iterationCount должен быть > 0");

        if (config.threadCount() <= 0)
            throw new IllegalArgumentException("threads должен быть > 0");

        if (config.gamma() <= 0)
            throw new IllegalArgumentException("gamma должна быть > 0");

        if (config.symmetryLevel() < 1)
            throw new IllegalArgumentException("symmetryLevel должен быть >= 1");

        if (config.transformationConfigs() == null
            || config.transformationConfigs().isEmpty())
            throw new IllegalArgumentException("TransformationConfig не заданы");

        if (config.outputPath() == null)
            throw new IllegalArgumentException("outputPath не задан");

        config.transformationConfigs().forEach(t -> {
            if (t.weight() < 0)
                throw new IllegalArgumentException("Веса трансформаций должны быть >= 0");
        });
    }
}
