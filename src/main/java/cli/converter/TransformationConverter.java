package cli.converter;

import picocli.CommandLine.ITypeConverter;
import render.transformation.Transformation;
import render.transformation.TransformationFactory;

public class TransformationConverter implements ITypeConverter<Transformation> {
    @Override
    public Transformation convert(String value) throws Exception {
        String[] parts = value.split(":");
        String name = parts[0];
        double weight = Double.parseDouble(parts[1]);

        return TransformationFactory.createTransformation(name, weight);
    }
}

//"Конфигурация применяемых методов трансформации формата <функция_N>:<вес_функции>,<функция_N>:<вес_функции>",
