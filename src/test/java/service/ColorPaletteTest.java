package service;

import model.AppConfig;
import model.TransformationType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ColorPaletteTest {

    @Test
    @DisplayName("Должен создавать цвета по умолчанию при отсутствии кастомных")
    void constructor_ShouldCreateDefaultColorsWhenNoCustom() {
        AppConfig config = new AppConfig(
            800, 600, 12345L, 1000,
            Path.of("test.png"), 1, null,
            List.of(), 2.2, null, true, 1
        );

        ColorPalette palette = new ColorPalette(config);

        for (TransformationType type : TransformationType.values()) {
            Color color = palette.getColor(type);
            assertNotNull(color);
            assertTrue(color.getRed() >= 0 && color.getRed() <= 255);
            assertTrue(color.getGreen() >= 0 && color.getGreen() <= 255);
            assertTrue(color.getBlue() >= 0 && color.getBlue() <= 255);
        }
    }

    @Test
    @DisplayName("Должен использовать кастомные цвета при наличии")
    void constructor_ShouldUseCustomColorsWhenProvided() {
        Map<TransformationType, String> customColors = Map.of(
            TransformationType.SWIRL, "#FF0000",
            TransformationType.HEART, "#00FF00"
        );

        AppConfig config = new AppConfig(
            800, 600, 12345L, 1000,
            Path.of("test.png"), 1, null,
            List.of(), 2.2, customColors, true, 1
        );

        ColorPalette palette = new ColorPalette(config);

        assertEquals(Color.RED, palette.getColor(TransformationType.SWIRL));
        assertEquals(Color.GREEN, palette.getColor(TransformationType.HEART));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при невалидном HEX цвете")
    void constructor_ShouldThrowForInvalidHexColor() {
        Map<TransformationType, String> invalidColors = Map.of(
            TransformationType.SWIRL, "NOT_A_COLOR"
        );

        AppConfig config = new AppConfig(
            800, 600, 12345L, 1000,
            Path.of("test.png"), 1, null,
            List.of(), 2.2, invalidColors, true, 1
        );

        assertThrows(NumberFormatException.class, () -> new ColorPalette(config));
    }

    @Test
    @DisplayName("Должен возвращать одинаковые цвета при одинаковом seed")
    void constructor_ShouldReturnSameColorsForSameSeed() {
        AppConfig config1 = new AppConfig(
            800, 600, 77777L, 1000,
            Path.of("test1.png"), 1, null,
            List.of(), 2.2, null, true, 1
        );

        AppConfig config2 = new AppConfig(
            800, 600, 77777L, 1000,
            Path.of("test2.png"), 1, null,
            List.of(), 2.2, null, true, 1
        );

        ColorPalette palette1 = new ColorPalette(config1);
        ColorPalette palette2 = new ColorPalette(config2);

        for (TransformationType type : TransformationType.values()) {
            assertEquals(palette1.getColor(type), palette2.getColor(type));
        }
    }

    @Test
    @DisplayName("Должен возвращать разные цвета при разном seed")
    void constructor_ShouldReturnDifferentColorsForDifferentSeed() {
        AppConfig config1 = new AppConfig(
            800, 600, 11111L, 1000,
            Path.of("test1.png"), 1, null,
            List.of(), 2.2, null, true, 1
        );

        AppConfig config2 = new AppConfig(
            800, 600, 99999L, 1000,
            Path.of("test2.png"), 1, null,
            List.of(), 2.2, null, true, 1
        );

        ColorPalette palette1 = new ColorPalette(config1);
        ColorPalette palette2 = new ColorPalette(config2);

        boolean allSame = true;
        for (TransformationType type : TransformationType.values()) {
            if (!palette1.getColor(type).equals(palette2.getColor(type))) {
                allSame = false;
                break;
            }
        }

        assertFalse(allSame, "Цвета должны отличаться при разных seed");
    }
}
