package render.transformation;

import java.awt.Color;


public class SinusoidalTransformation extends AbstractTransformation{
    public SinusoidalTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double y, double x) {
        double[] affineResult = affineTransformation.apply(y, x);
        double y1 = affineResult[0];
        double x1 = affineResult[1];

        double x2 = Math.sin(x1);
        double y2 = Math.sin(y1);

        return new double[]{y2, x2};
    }
}
