package render.transformation;

import java.awt.Color;

public class PolarTransformation extends AbstractTransformation {
    public PolarTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double x, double y) {
        double[] affineResult = affineTransformation.apply(x, y);
        double x1 = affineResult[0];
        double y1 = affineResult[1];

        double x2 = Math.atan2(y1, x1) / Math.PI;
        double y2 = Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2)) - 1;

        return new double[] {x2, y2};
    }
}
