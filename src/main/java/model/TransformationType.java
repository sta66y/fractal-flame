package model;

import java.awt.Color;
import render.transformation.*;

/** Типы трансформаций фрактала. Каждый тип связан с конкретным классом трансформации. */
public enum TransformationType {
    HEART("heart", HeartTransformation::new),
    POLAR("polar", PolarTransformation::new),
    HORSESHOE("horseshoe", HorseshoeTransformation::new),
    LINEAR("linear", LinearTransformation::new),
    SINUSOIDAL("sinusoidal", SinusoidalTransformation::new),
    SWIRL("swirl", SwirlTransformation::new);

    private final String configName;
    private final TransformationCreator creator;

    @FunctionalInterface
    public interface TransformationCreator {
        AbstractTransformation create(double weight, Color color, AffineTransformation affine);
    }

    TransformationType(String configName, TransformationCreator creator) {
        this.configName = configName;
        this.creator = creator;
    }

    public AbstractTransformation create(double weight, Color color, AffineTransformation affine) {
        return creator.create(weight, color, affine);
    }

    public String getConfigName() {
        return configName;
    }

    public static TransformationType fromConfigName(String configName) {
        if (configName == null) {
            throw new IllegalArgumentException("Config name cannot be null");
        }

        String searchName = configName.trim();
        for (TransformationType type : values()) {
            if (String.CASE_INSENSITIVE_ORDER.compare(type.configName, searchName) == 0) {
                return type;
            }
        }
        throw new IllegalArgumentException("Неизвестная трансформация: " + configName);
    }
}
