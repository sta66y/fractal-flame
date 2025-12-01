package render.transformation;

import java.awt.Color;

public class TransformationFactory {
    public static Transformation createTransformation(String name, double weight) {
        return switch (name) {
            case "heart" -> new HeartTransformation(weight, Color.RED, new AffineTransformation());
            case "polar" -> new PolarTransformation(weight, Color.RED, new AffineTransformation());
            default -> throw new IllegalStateException("Unexpected value: " + name);
        };
    }
}
