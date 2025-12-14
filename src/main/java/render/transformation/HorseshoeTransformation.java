package render.transformation;

import java.awt.Color;

public class HorseshoeTransformation extends AbstractTransformation {
    public HorseshoeTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double x, double y) {
        double[] affineResult = affineTransformation.apply(x, y);
        double x1 = affineResult[0];
        double y1 = affineResult[1];

        double sqrt = Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2));

        double x2 = (x1 - y1) * (x1 + y1) / sqrt;
        double y2 = (2 * x1 * y1) / sqrt;

        return new double[] {x2, y2};
    }
}
