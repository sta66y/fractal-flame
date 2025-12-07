package cli.converter;

import model.AffineParams;
import model.TransformationConfig;
import picocli.CommandLine.ITypeConverter;
import java.util.ArrayList;
import java.util.List;

public class TransformationConfigConverter implements ITypeConverter<List<TransformationConfig>> {
    @Override
    public List<TransformationConfig> convert(String s) throws Exception {
        List<TransformationConfig> transformationConfigs = new ArrayList<>();

        String[] parts = s.split(",");
        for (String part : parts) {
            String[] transformation = part.split(":");

            TransformationConfig transformationConfig =
                new TransformationConfig(transformation[0], Double.parseDouble(transformation[1]));

            transformationConfigs.add(transformationConfig);
        }

        return transformationConfigs;
    }
}
