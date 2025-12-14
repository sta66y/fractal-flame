package cli.converter;

import java.util.ArrayList;
import java.util.List;
import model.TransformationConfig;
import model.TransformationType;
import picocli.CommandLine.ITypeConverter;

/**
 * Конвертер строки в список конфигураций трансформаций.
 * Формат: функция:вес,функция:вес...
 */
public class TransformationConfigConverter implements ITypeConverter<List<TransformationConfig>> {
    @Override
    public List<TransformationConfig> convert(String s) {
        List<TransformationConfig> transformationConfigs = new ArrayList<>();

        String[] parts = s.split(",");
        for (String part : parts) {
            String[] transformation = part.split(":");

            if (transformation.length != 2) {
                throw new IllegalArgumentException("Некорректный ввод трансформации и весов");
            }

            TransformationType type = TransformationType.fromConfigName(transformation[0]);

            try {
                TransformationConfig transformationConfig =
                    new TransformationConfig(type, Double.parseDouble(transformation[1]));

                transformationConfigs.add(transformationConfig);
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Не удалось спарсить вес трансформации в double");
            }
        }

        return transformationConfigs;
    }
}
