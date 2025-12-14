package cli.converter;

import model.TransformationConfig;
import model.TransformationType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransformationConfigConverterTest {

    private final TransformationConfigConverter converter = new TransformationConfigConverter();

    @Test
    @DisplayName("Должен корректно парсить одиночную трансформацию")
    void convert_ShouldParseSingleTransformation() {
        List<TransformationConfig> result = converter.convert("swirl:1.0");

        assertEquals(1, result.size());
        assertEquals(TransformationType.SWIRL, result.get(0).type());
        assertEquals(1.0, result.get(0).weight());
    }

    @Test
    @DisplayName("Должен корректно парсить несколько трансформаций")
    void convert_ShouldParseMultipleTransformations() {
        List<TransformationConfig> result = converter.convert("swirl:1.0,heart:0.5,polar:2.0");

        assertEquals(3, result.size());
        assertEquals(TransformationType.SWIRL, result.get(0).type());
        assertEquals(TransformationType.HEART, result.get(1).type());
        assertEquals(TransformationType.POLAR, result.get(2).type());

        assertEquals(1.0, result.get(0).weight());
        assertEquals(0.5, result.get(1).weight());
        assertEquals(2.0, result.get(2).weight());
    }

    @Test
    @DisplayName("Должен быть регистронезависимым")
    void convert_ShouldBeCaseInsensitive() {
        List<TransformationConfig> result = converter.convert("SWIRL:1.0,HeArT:2.0");

        assertEquals(TransformationType.SWIRL, result.get(0).type());
        assertEquals(TransformationType.HEART, result.get(1).type());
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при неверном формате")
    void convert_ShouldThrowException_WhenWrongFormat() {
        assertThrows(IllegalArgumentException.class, () -> converter.convert("swirl"));
        assertThrows(IllegalArgumentException.class, () -> converter.convert("swirl:1.0:extra"));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при неизвестной трансформации")
    void convert_ShouldThrowException_WhenUnknownTransformation() {
        assertThrows(IllegalArgumentException.class, () -> converter.convert("frgdh:1.0"));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при нечисловом весе")
    void convert_ShouldThrowException_WhenNonNumericWeight() {
        assertThrows(NumberFormatException.class, () -> converter.convert("swirl:qqq"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  "})
    @DisplayName("Должен выбрасывать исключение для пустой строки")
    void convert_ShouldThrowException_WhenEmptyString(String input) {
        assertThrows(IllegalArgumentException.class, () -> converter.convert(input));
    }
}
