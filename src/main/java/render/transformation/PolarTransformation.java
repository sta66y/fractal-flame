package render.transformation;

import java.awt.Color;


public class PolarTransformation extends AbstractTransformation{
    public PolarTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double y, double x) {
        double[] affineResult = affineTransformation.apply(y, x);
        double y1 = affineResult[0];
        double x1 = affineResult[1];

        double x2 = Math.atan2(y1, x1) / Math.PI;
        double y2 = Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2)) - 1;

        return new double[]{y2, x2};
    }
}
