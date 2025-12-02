package render.transformation;

import java.awt.Color;


public class HeartTransformation extends AbstractTransformation{
    public HeartTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        super(weight, color, affineTransformation);
    }

    @Override
    public double[] apply(double x, double y) {
        double[] affineResult = affineTransformation.apply(x, y);
        double x1 = affineResult[0];
        double y1 = affineResult[1];

        double sqrt = Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2));
        double multiply = sqrt * Math.atan2(y1, x1);

        double x2 = sqrt * Math.sin(multiply);
        double y2 = -sqrt * Math.cos(multiply);

        return new double[]{x2, y2};
    }

}
