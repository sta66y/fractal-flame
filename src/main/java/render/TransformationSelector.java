package render;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;

public class TransformationSelector {
    private static final Logger logger = LogManager.getLogger(TransformationSelector.class);

    private final TreeMap<Double, Transformation> scaleWeights;

    public TransformationSelector(List<Transformation> transformations) {
        this.scaleWeights = getScaleWeights(transformations);
    }

    Transformation getRandomTransformation(Random currentRandom) {
        double maxScale = scaleWeights.lastKey();
        double randomScale = currentRandom.nextDouble() * maxScale;
        Map.Entry<Double, Transformation> entry = scaleWeights.ceilingEntry(randomScale);
        return entry.getValue();
    }

    private TreeMap<Double, Transformation> getScaleWeights(List<Transformation> transformations) {
        logger.info("Генерация шкалы весов для {} преобразований", transformations.size());

        TreeMap<Double, Transformation> scale = new TreeMap<>();
        double total = 0;

        for (Transformation transformation : transformations) {
            double weight = transformation.getWeight();
            total += weight;
            scale.put(total, transformation);
        }

        logger.info("Сумма весов преобразований: {}", total);
        return scale;
    }
}
