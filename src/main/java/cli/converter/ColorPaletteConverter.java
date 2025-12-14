package cli.converter;

import model.TransformationType;
import picocli.CommandLine.ITypeConverter;
import java.util.HashMap;
import java.util.Map;

public class ColorPaletteConverter implements ITypeConverter<Map<TransformationType, String>> {
    @Override
    public Map<TransformationType, String> convert(String s) {
        Map<TransformationType, String> colors = new HashMap<>();

        String[] parts = s.split(",");
        for (String part : parts) {
            String[] transformation = part.split(":");

            if (transformation.length != 2) {
                throw new IllegalArgumentException("Некорректный ввод трансформации и цвета");
            }

            TransformationType type = TransformationType.fromConfigName(transformation[0]);
            String colorHex = transformation[1];

            try {
                colors.put(type, colorHex);
            } catch (NumberFormatException _) {
                throw new NumberFormatException("Не удалось спарсить цвет трансформации");
            }
        }

        return colors;
    }
}
