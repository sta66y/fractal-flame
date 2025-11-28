package render.transformation;

import java.awt.Color;


public class LinearTransformation extends AbstractTransformation{
    public LinearTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double y, double x) {
        double[] affineResult = affineTransformation.apply(y, x);
        double y1 = affineResult[0];
        double x1 = affineResult[1];

        return new double[]{y1, x1};
    }
}
