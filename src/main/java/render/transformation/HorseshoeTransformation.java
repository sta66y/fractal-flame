package render.transformation;

import java.awt.Color;


public class HorseshoeTransformation extends AbstractTransformation{
    public HorseshoeTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double y, double x) {
        double[] affineResult = affineTransformation.apply(y, x);
        double y1 = affineResult[0];
        double x1 = affineResult[1];

        double sqrt = Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2));

        double x2 = 1/sqrt * ((x1 - y1) * (x1 + y1));
        double y2 = 2 * x1 * y1;

        return new double[]{y2, x2};
    }
}
