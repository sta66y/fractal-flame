package reader;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import model.Config;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class JsonReaderTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Должен корректно читать валидный JSON конфиг")
    void readJson_ShouldReadValidConfig() throws IOException {
        String json =
                """
            {
                "size": {
                    "width": 1920,
                    "height": 1080
                },
                "iteration_count": 2500,
                "output_path": "result.png",
                "functions": [
                    {
                        "name": "swirl",
                        "weight": 1.0
                    }
                ]
            }
            """;

        Path configFile = tempDir.resolve("config.json");
        Files.writeString(configFile, json);

        Config config = JsonReader.readJson(configFile);

        assertNotNull(config);
        assertEquals(1920, config.getSize().width());
        assertEquals(1080, config.getSize().height());
        assertEquals(2500, config.getIterationCount());
        assertEquals("result.png", config.getOutputPath().toString());
        assertEquals(1, config.getTransformations().size());
        assertEquals("swirl", config.getTransformations().get(0).name());
        assertEquals(1.0, config.getTransformations().get(0).weight());
    }

    @Test
    @DisplayName("Должен читать конфиг со всеми полями")
    void readJson_ShouldReadFullConfig() throws IOException {
        String json =
                """
            {
                "size": {
                    "width": 800,
                    "height": 600
                },
                "iteration_count": 1000,
                "output_path": "test.png",
                "threads": 4,
                "seed": 12345,
                "functions": [
                    {
                        "name": "swirl",
                        "weight": 1.0
                    },
                    {
                        "name": "heart",
                        "weight": 0.5
                    }
                ],
                "affine_params": [
                    {
                        "a": 1.0,
                        "b": 0.0,
                        "c": 0.0,
                        "d": 1.0,
                        "e": 0.0,
                        "f": 0.0
                    }
                ],
                "gamma": 2.2,
                "enable_gamma": true,
                "symmetry_level": 3
            }
            """;

        Path configFile = tempDir.resolve("config.json");
        Files.writeString(configFile, json);

        Config config = JsonReader.readJson(configFile);

        assertEquals(800, config.getSize().width());
        assertEquals(600, config.getSize().height());
        assertEquals(1000, config.getIterationCount());
        assertEquals(4, config.getThreads());
        assertEquals(12345L, config.getSeed());
        assertEquals(2.2, config.getGamma());
        assertTrue(config.isGammaCorrectionEnabled());
        assertEquals(3, config.getSymmetryLevel());
        assertEquals(2, config.getTransformations().size());
        assertEquals(1, config.getAffineParams().size());
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при несуществующем файле")
    void readJson_ShouldThrowException_WhenFileNotFound() {
        Path nonExistentFile = tempDir.resolve("nonexistent.json");

        IOException exception = assertThrows(IOException.class, () -> JsonReader.readJson(nonExistentFile));

        assertTrue(exception.getMessage().contains("IO ошибка"));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при невалидном JSON")
    void readJson_ShouldThrowException_WhenInvalidJson() throws IOException {
        String invalidJson = "{ invalid }";

        Path configFile = tempDir.resolve("config.json");
        Files.writeString(configFile, invalidJson);

        IOException exception = assertThrows(IOException.class, () -> JsonReader.readJson(configFile));

        assertTrue(exception.getMessage().contains("Ошибка чтения файла")
                || exception.getMessage().contains("Ошибка преобразования JSON"));
    }

    @Test
    @DisplayName("Должен выбрасывать исключение при несоответствии схеме")
    void readJson_ShouldThrowException_WhenSchemaMismatch() throws IOException {
        String wrongJson = """
            {
                "fdf": "asda"
            }
            """;

        Path configFile = tempDir.resolve("config.json");
        Files.writeString(configFile, wrongJson);

        IOException exception = assertThrows(IOException.class, () -> JsonReader.readJson(configFile));

        assertTrue(exception.getMessage().contains("Ошибка преобразования JSON"));
    }

    @Test
    @DisplayName("Должен читать конфиг без опциональных полей")
    void readJson_ShouldReadConfigWithoutOptionalFields() throws IOException {
        String minimalJson =
                """
            {
                "size": {
                    "width": 1920,
                    "height": 1080
                },
                "iteration_count": 2500,
                "output_path": "result.png",
                "functions": [
                    {
                        "name": "swirl",
                        "weight": 1.0
                    }
                ]
            }
            """;

        Path configFile = tempDir.resolve("config.json");
        Files.writeString(configFile, minimalJson);

        Config config = JsonReader.readJson(configFile);

        assertNotNull(config);
        assertNull(config.getThreads());
        assertNull(config.getSeed());
        assertNull(config.getAffineParams());
        assertNull(config.isGammaCorrectionEnabled());
        assertNull(config.getSymmetryLevel());
    }
}
