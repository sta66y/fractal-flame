package render.transformation;

public class AffineTransformation {
    private final double a, b, c, d, e, f;

    public AffineTransformation(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    public double[] apply(double y, double x) {
        return new double[]{
            a * x + b * y + c,
            d * x + e * y + f
        };
    }
}
