package render.transformation;

import model.AffineParams;
import java.awt.Color;

public class TransformationFactory {
    public static Transformation createTransformation(String name, double weight, AffineParams affineParams) {
        return switch (name) {
            case "heart" -> new HeartTransformation(weight, Color.RED, AffineTransformation.create(affineParams));
            case "polar" -> new PolarTransformation(weight, Color.RED, AffineTransformation.create(affineParams));
            case "horseshoe" -> new HorseshoeTransformation(weight, Color.RED, AffineTransformation.create(affineParams));
            case "linear" -> new LinearTransformation(weight, Color.RED, AffineTransformation.create(affineParams));
            case "sinusoidal" -> new SinusoidalTransformation(weight, Color.RED, AffineTransformation.create(affineParams));
            default -> throw new IllegalStateException("Unexpected value: " + name);
        };
    }
}
