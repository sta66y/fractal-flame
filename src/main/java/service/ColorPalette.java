package service;

import model.AppConfig;
import model.TransformationType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class ColorPalette {
    private static final Logger logger = LogManager.getLogger(ColorPalette.class);

    private final Random random;
    private final Map<TransformationType, Color> colors = new HashMap<>();

    public ColorPalette(AppConfig config) {
        random = new Random(config.seed());
        setDefaultColors();

        if (config.customColors() != null) {
            logger.info("Загрузка кастомных цветов...");
            try {
                for (Map.Entry<TransformationType, String> entry : config.customColors().entrySet()) {
                    colors.put(entry.getKey(), Color.decode(entry.getValue()));
                }
            } catch (NumberFormatException _) {
                throw new NumberFormatException("Ошибка парсинга кастомных цветов");
            }

        } else {
            logger.warn("Кастомных цветов не обнаружено");
        }
    }

    private void setDefaultColors() {
        logger.info("Генерация рандомных цветов...");
        for (TransformationType type : TransformationType.values()) {
            Color randomColor = new Color(
                random.nextInt(256),
                random.nextInt(256),
                random.nextInt(256)
            );
            colors.put(type, randomColor);
        }
    }

    public Color getColor(TransformationType type) {
        return colors.get(type);
    }
}
