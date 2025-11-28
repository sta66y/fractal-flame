package render.transformation;

import java.util.Random;

public class AffineTransformation {
    private double a, b, c, d, e, f;
    private Random random;


    public AffineTransformation(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    public AffineTransformation() {
        random = new Random();
        generateAffineParams();
    }

    private void generateAffineParams() {
        a = random.nextDouble(-0.7, 0.7);
        e = random.nextDouble(-0.7, 0.7);
        b = random.nextDouble(-0.5, 0.5);
        d = random.nextDouble(-0.5, 0.5);
        c = random.nextDouble(-1, 1);
        f = random.nextDouble(-1, 1);
    }

    public double[] apply(double y, double x) {
        return new double[]{
            a * x + b * y + c,
            d * x + e * y + f
        };
    }
}
