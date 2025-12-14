package render.transformation;

import java.awt.Color;

public class SinusoidalTransformation extends AbstractTransformation {
    public SinusoidalTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double x, double y) {
        double[] affineResult = affineTransformation.apply(x, y);
        double x1 = affineResult[0];
        double y1 = affineResult[1];

        double x2 = Math.sin(x1);
        double y2 = Math.sin(y1);

        return new double[] {x2, y2};
    }
}
