package render.transformation;

import model.Color;

public interface Transformation {
    int getWeight();
    Color getColor();
    double[] apply(double x, double y);
}
