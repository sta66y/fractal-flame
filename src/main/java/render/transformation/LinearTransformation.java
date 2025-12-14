package render.transformation;

import java.awt.Color;

public class LinearTransformation extends AbstractTransformation {
    public LinearTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double x, double y) {
        double[] affineResult = affineTransformation.apply(x, y);
        double x1 = affineResult[0];
        double y1 = affineResult[1];

        return new double[] {x1, y1};
    }
}
