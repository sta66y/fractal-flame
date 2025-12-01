package cli.converter;

import model.AffineParams;
import picocli.CommandLine.ITypeConverter;

public class AffineParamsConverter implements ITypeConverter<AffineParams> {
    @Override
    public AffineParams convert(String s) throws Exception {
        String[] parts = s.split(",");
        double a = Double.parseDouble(parts[0]);
        double b = Double.parseDouble(parts[1]);
        double c = Double.parseDouble(parts[2]);
        double d = Double.parseDouble(parts[3]);
        double e = Double.parseDouble(parts[4]);
        double f = Double.parseDouble(parts[5]);

        return new AffineParams(a, b, c, d, e, f);
    }
}
