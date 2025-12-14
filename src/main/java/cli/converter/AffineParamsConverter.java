package cli.converter;

import java.util.ArrayList;
import java.util.List;
import model.AffineParams;
import picocli.CommandLine.ITypeConverter;

/**
 * Конвертер строки в список аффинных параметров.
 * Формат: a,b,c,d,e,f/a,b,c,d,e,f...
 */
public class AffineParamsConverter implements ITypeConverter<List<AffineParams>> {

    private static final int COUNT_PARAMS = 6;

    @Override
    public List<AffineParams> convert(String s) {
        List<AffineParams> affineParams = new ArrayList<>();

        String[] parts = s.split("/");
        for (String part : parts) {
            String[] affine = part.split(",");

            if (affine.length != COUNT_PARAMS)
                throw new IllegalArgumentException("Количество параметров в одном из блоков не равно 6");

            try {
                double a = Double.parseDouble(affine[0]);
                double b = Double.parseDouble(affine[1]);
                double c = Double.parseDouble(affine[2]);
                double d = Double.parseDouble(affine[3]);
                double e = Double.parseDouble(affine[4]);
                double f = Double.parseDouble(affine[5]);
                affineParams.add(AffineParams.create(a, b, c, d, e, f));
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Один или несколько параметров невозможно спарсить в double");
            }
        }

        return affineParams;
    }
}
