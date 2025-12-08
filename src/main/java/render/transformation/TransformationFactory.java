package render.transformation;

import model.AffineParams;
import model.AppConfig;
import model.TransformationConfig;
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
                Color.decode("#A2231D"),
                affine
            );
            case "polar" -> new PolarTransformation(
                weight,
                Color.decode("#7FC7FF"),
                affine
            );
            case "horseshoe" -> new HorseshoeTransformation(
                weight,
                Color.decode("#FFFF99"),
                affine
            );
            case "linear" -> new LinearTransformation(
                weight,
                Color.decode("#465945"),
                affine
            );
            case "sinusoidal" -> new SinusoidalTransformation(
                weight,
                Color.decode("#FFDE5A"),
                affine
            );
            case "swirl" -> new SwirlTransformation(
                weight,
                Color.white,
                affine
            );
            default -> throw new IllegalStateException("Unexpected value: " + name);
        };
    }

    public static List<Transformation> build(AppConfig config) throws IOException {
        if (config.transformationConfigs() == null)
            throw new IOException("Не выбраны трансформации");

        List<Transformation> list = new ArrayList<>();

        for (int i = 0; i < config.transformationConfigs().size(); i++) {
            TransformationConfig transformationConfig = config.transformationConfigs().get(i);

            String name = transformationConfig.name();
            double weight = transformationConfig.weight();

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
