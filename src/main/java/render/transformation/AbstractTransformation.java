package render.transformation;

import java.awt.Color;

public abstract class AbstractTransformation implements Transformation{

    protected final int weight;
    protected final Color color;
    protected final AffineTransformation affineTransformation;

    public AbstractTransformation(int weight, Color color, AffineTransformation affineTransformation) {
        this.weight = weight;
        this.color = color;
        this.affineTransformation = affineTransformation;
    }

    @Override
    public int getWeight() {
        return weight;
    }

    @Override
    public Color getColor() {
        return color;
    }
}
