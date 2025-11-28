package render.transformation;

import java.awt.Color;

public interface Transformation {
    int getWeight();
    Color getColor();
    double[] apply(double y, double x);
}
