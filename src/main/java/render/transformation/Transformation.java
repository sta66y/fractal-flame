package render.transformation;

import java.awt.Color;

/** Интерфейс трансформации - определяет базовые операции. */
public interface Transformation {
    double getWeight();

    Color getColor();

    double[] apply(double x, double y);
}
