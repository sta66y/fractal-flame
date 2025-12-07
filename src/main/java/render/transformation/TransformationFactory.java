package render.transformation;

import model.AffineParams;
import model.AppConfig;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TransformationFactory {
    private static final Logger logger = LogManager.getLogger(TransformationFactory.class);

    private static Transformation createTransformation(String name, double weight, AffineParams params) {
        AffineTransformation affine = new AffineTransformation(params);

        return switch (name) {
            case "heart" -> new HeartTransformation(
                weight,
                Color.RED,
                affine
            );
            case "polar" -> new PolarTransformation(
                weight,
                Color.BLUE,
                affine
            );
            case "horseshoe" -> new HorseshoeTransformation(
                weight,
                Color.YELLOW,
                affine
            );
            case "linear" -> new LinearTransformation(
                weight,
                Color.GREEN,
                affine
            );
            case "sinusoidal" -> new SinusoidalTransformation(
                weight,
                Color.MAGENTA,
                affine
            );
            default -> throw new IllegalStateException("Unexpected value: " + name);
        };
    }

    public static List<Transformation> build(AppConfig config) throws IOException {
        if (config.transformationStrings() == null || config.transformationStrings().isEmpty())
            throw new IOException("Не выбраны трансформации");

        List<Transformation> list = new ArrayList<>();

        for (int i = 0; i < config.transformationStrings().size(); i++) {
            String str = config.transformationStrings().get(i);

            String[] parts = str.split(":");
            String name = parts[0];
            double weight = Double.parseDouble(parts[1]);

            AffineParams params = getAffine(config, i);

            list.add(TransformationFactory.createTransformation(name, weight, params));
        }

        return list;
    }

    private static AffineParams getAffine(AppConfig config, int index) {
        List<AffineParams> params = config.affineParams();
        if (params == null) return AffineParams.create();
        if (params.size() == 1) return params.getFirst();
        return params.get(index);
    }
}
