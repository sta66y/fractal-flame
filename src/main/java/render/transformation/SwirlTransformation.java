package render.transformation;

import java.awt.Color;

public class SwirlTransformation extends AbstractTransformation {

    public SwirlTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double x, double y) {
        double[] affineResult = affineTransformation.apply(x, y);
        double x1 = affineResult[0];
        double y1 = affineResult[1];

        double r = Math.sqrt(x1 * x1 + y1 * y1);

        if (r < 1e-10) {
            return new double[] {x1, y1};
        }

        double theta = Math.atan2(y1, x1);

        double k = 1.0;
        double newTheta = theta + k * r;

        double x2 = r * Math.cos(newTheta);
        double y2 = r * Math.sin(newTheta);

        return new double[] {x2, y2};
    }
}
