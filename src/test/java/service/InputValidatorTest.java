package service;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.List;
import model.AppConfig;
import model.TransformationConfig;
import model.TransformationType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    @DisplayName("Должен пропускать валидную конфигурацию")
    void validate_ShouldAcceptValidConfig() {
        AppConfig config = new AppConfig(
                800,
                600,
                12345L,
                1000,
                Path.of("output.png"),
                4,
                null,
                List.of(new TransformationConfig(TransformationType.LINEAR, 1.0)),
                2.2,
                null,
                true,
                3);

        assertDoesNotThrow(() -> InputValidator.validate(config));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при некорректном размере")
    void validate_ShouldThrowForInvalidSize() {
        AppConfig invalidWidth = new AppConfig(
                0,
                600,
                12345L,
                1000,
                Path.of("test.png"),
                1,
                null,
                List.of(new TransformationConfig(TransformationType.LINEAR, 1.0)),
                2.2,
                null,
                true,
                1);

        AppConfig invalidHeight = new AppConfig(
                800,
                -5,
                12345L,
                1000,
                Path.of("test.png"),
                1,
                null,
                List.of(new TransformationConfig(TransformationType.LINEAR, 1.0)),
                2.2,
                null,
                true,
                1);

        assertThrows(IllegalArgumentException.class, () -> InputValidator.validate(invalidWidth));
        assertThrows(IllegalArgumentException.class, () -> InputValidator.validate(invalidHeight));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при некорректном количестве итераций")
    void validate_ShouldThrowForInvalidIterationCount() {
        AppConfig config = new AppConfig(
                800,
                600,
                12345L,
                0,
                Path.of("test.png"),
                1,
                null,
                List.of(new TransformationConfig(TransformationType.LINEAR, 1.0)),
                2.2,
                null,
                true,
                1);

        assertThrows(IllegalArgumentException.class, () -> InputValidator.validate(config));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при отсутствии трансформаций")
    void validate_ShouldThrowForMissingTransformations() {
        AppConfig config = new AppConfig(
                800,
                600,
                12345L,
                1000,
                Path.of("test.png"),
                1,
                null,
                null, // нет трансформаций
                2.2,
                null,
                true,
                1);

        assertThrows(IllegalArgumentException.class, () -> InputValidator.validate(config));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при отрицательном весе трансформации")
    void validate_ShouldThrowForNegativeTransformationWeight() {
        AppConfig config = new AppConfig(
                800,
                600,
                12345L,
                1000,
                Path.of("test.png"),
                1,
                null,
                List.of(new TransformationConfig(TransformationType.LINEAR, -1.0)),
                2.2,
                null,
                true,
                1);

        assertThrows(IllegalArgumentException.class, () -> InputValidator.validate(config));
    }
}
