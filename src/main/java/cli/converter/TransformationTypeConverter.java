package cli.converter;

import model.TransformationType;
import picocli.CommandLine.ITypeConverter;

/**
 * Конвертер строки в тип трансформации.
 * Регистронезависимый.
 */
public class TransformationTypeConverter implements ITypeConverter<TransformationType> {
    @Override
    public TransformationType convert(String s) {
        return TransformationType.fromConfigName(s.toLowerCase());
    }
}
