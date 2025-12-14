package render;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.transformation.Transformation;

/**
 * Селектор преобразований с весами. Выбирает случайное преобразование
 * на основе их весовых коэффициентов. Использует TreeMap для
 * эффективного поиска по шкале накопленных весов.
 */
public class TransformationSelector {
    private static final Logger logger = LogManager.getLogger(TransformationSelector.class);

    /** Шкала накопленных весов: (сумма весов) -> преобразование */
    private final TreeMap<Double, Transformation> scaleWeights;

    /**
     * @param transformations список преобразований с весами
     */
    public TransformationSelector(List<Transformation> transformations) {
        this.scaleWeights = buildWeightScale(transformations);
    }

    /**
     * Выбирает случайное преобразование по весам.
     *
     * @param currentRandom генератор случайных чисел
     * @return выбранное преобразование
     */
    Transformation getRandomTransformation(Random currentRandom) {
        double maxScale = scaleWeights.lastKey();
        double randomScale = currentRandom.nextDouble() * maxScale;
        Map.Entry<Double, Transformation> entry = scaleWeights.ceilingEntry(randomScale);
        return entry.getValue();
    }

    /**
     * Строит шкалу накопленных весов для взвешенного выбора.
     *
     * @param transformations список преобразований
     * @return TreeMap с накопленными весами
     */
    private TreeMap<Double, Transformation> buildWeightScale(List<Transformation> transformations) {
        logger.info("Построение шкалы весов для {} преобразований", transformations.size());

        TreeMap<Double, Transformation> scale = new TreeMap<>();
        double totalWeight = 0;

        for (Transformation transformation : transformations) {
            double weight = transformation.getWeight();
            totalWeight += weight;
            scale.put(totalWeight, transformation);
        }

        logger.info("Суммарный вес преобразований: {}", totalWeight);
        return scale;
    }
}
