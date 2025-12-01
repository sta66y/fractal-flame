package render.transformation;

import java.awt.Color;

public abstract class AbstractTransformation implements Transformation{

    protected final double weight;
    protected final Color color;
    protected final AffineTransformation affineTransformation;

    public AbstractTransformation(double weight, Color color, AffineTransformation affineTransformation) {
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

    // необходимы для того, чтобы в множестве трансформаций была только одна трансформация одного типа
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;

        return this.getClass() == o.getClass();
    }

    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
}
