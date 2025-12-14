package reader;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Path;
import model.Config;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Читает JSON конфигурацию из файла.
 * Использует Jackson для десериализации.
 */
public class JsonReader {
    private static final Logger logger = LogManager.getLogger(JsonReader.class);

    public static Config readJson(Path path) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        logger.info("Чтение конфига из {}...", path);

        try {
            return mapper.readValue(path.toFile(), Config.class);
        } catch (StreamReadException e) {
            throw new IOException("Ошибка чтения файла output " + e.getMessage());
        } catch (DatabindException e) {
            throw new IOException("Ошибка преобразования JSON " + e.getMessage());
        } catch (IOException e) {
            throw new IOException("IO ошибка с JSON " + e.getMessage());
        }
    }
}
