package service;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import model.AppConfig;
import model.TransformationType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Палитра цветов для преобразований. Генерирует случайные цвета по умолчанию, либо загружает пользовательские из
 * конфига. Гарантирует уникальный цвет для каждого типа преобразования.
 */
public final class ColorPalette {
    private static final Logger logger = LogManager.getLogger(ColorPalette.class);

    private final Random random;
    private final Map<TransformationType, Color> colors = new HashMap<>();

    /**
     * Создает палитру. Если в конфиге есть customColors - загружает их, иначе генерирует случайные цвета для всех типов
     * преобразований.
     *
     * @param config конфигурация приложения
     * @throws NumberFormatException если неверный формат цвета в конфиге
     */
    public ColorPalette(AppConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("Config cannot be null");
        }

        random = new Random(config.seed());

        if (config.customColors() != null && !config.customColors().isEmpty()) {
            logger.info("Загрузка кастомных цветов...");
            Map<TransformationType, Color> loadedColors = new HashMap<>();

            try {
                for (Map.Entry<TransformationType, String> entry :
                        config.customColors().entrySet()) {
                    loadedColors.put(entry.getKey(), Color.decode(entry.getValue()));
                }
                colors.putAll(loadedColors);
                return;
            } catch (NumberFormatException e) {
                logger.warn("Ошибка парсинга кастомных цветов, используются случайные", e);
            }
        } else {
            logger.warn("Кастомных цветов не обнаружено");
        }

        // Генерация случайных цветов (дефолтный вариант)
        setDefaultColors();
    }

    /** Заполняет палитру случайными цветами для всех типов преобразований. */
    private void setDefaultColors() {
        logger.info("Генерация рандомных цветов...");
        for (TransformationType type : TransformationType.values()) {
            Color randomColor = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            colors.put(type, randomColor);
        }
    }

    /**
     * Возвращает цвет для указанного типа преобразования.
     *
     * @param type тип преобразования
     * @return соответствующий цвет
     */
    public Color getColor(TransformationType type) {
        return colors.get(type);
    }
}
