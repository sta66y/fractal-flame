package render.transformation;

import model.AffineParams;
import java.util.Random;

public class AffineTransformation {
    private double a, b, c, d, e, f;
    private Random random;

    //TODO подумать про синглтон
    public static AffineTransformation create(AffineParams affineParams) {
        if (affineParams == null) {
            return new AffineTransformation();
        } else return new AffineTransformation(affineParams);
    }

    private AffineTransformation(AffineParams affineParams) {
        this.a = affineParams.a();
        this.b = affineParams.b();
        this.c = affineParams.c();
        this.d = affineParams.d();
        this.e = affineParams.e();
        this.f = affineParams.f();
    }

    private AffineTransformation() {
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
