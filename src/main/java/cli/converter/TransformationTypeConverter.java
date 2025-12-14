package cli.converter;

import model.TransformationType;
import picocli.CommandLine.ITypeConverter;

public class TransformationTypeConverter implements ITypeConverter<TransformationType> {
    @Override
    public TransformationType convert(String s) {
        return TransformationType.fromConfigName(s.toLowerCase());
    }
}
