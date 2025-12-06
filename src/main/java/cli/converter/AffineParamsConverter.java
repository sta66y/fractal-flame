package cli.converter;

import model.AffineParams;
import picocli.CommandLine.ITypeConverter;
import java.util.ArrayList;
import java.util.List;

public class AffineParamsConverter implements ITypeConverter<List<AffineParams>> {
    @Override
    public List<AffineParams> convert(String s) throws Exception {
        List<AffineParams> affineParams = new ArrayList<>();

        String[] parts = s.split(":");
        for (String part : parts) {
            String[] affine = part.split(",");

            if (affine.length != 6)
                throw new Exception("Количество параметров в одном из блоков не равно 6");

            double a = Double.parseDouble(affine[0]);
            double b = Double.parseDouble(affine[1]);
            double c = Double.parseDouble(affine[2]);
            double d = Double.parseDouble(affine[3]);
            double e = Double.parseDouble(affine[4]);
            double f = Double.parseDouble(affine[5]);

            affineParams.add(AffineParams.create(a, b, c, d, e, f));
        }

        return affineParams;
    }
}
