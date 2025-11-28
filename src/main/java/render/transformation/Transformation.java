package render.transformation;

import java.awt.Color;

public interface Transformation {
    double getWeight();
    Color getColor();
    double[] apply(double y, double x);
}
