package render.transformation;

import java.awt.Color;

/**
 * Базовая абстрактная трансформация.
 * Содержит общую логику для всех трансформаций.
 */
public abstract class AbstractTransformation implements Transformation {

    protected final double weight;
    protected final Color color;
    protected final AffineTransformation affineTransformation;

    protected AbstractTransformation(double weight, Color color, AffineTransformation affineTransformation) {
        this.weight = weight;
        this.color = color;
        this.affineTransformation = affineTransformation;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public Color getColor() {
        return color;
    }
}
