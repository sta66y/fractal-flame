package cli.converter;

import model.AffineParams;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AffineParamsConverterTest {
    private final AffineParamsConverter converter = new AffineParamsConverter();

    @Test
    @DisplayName("Должен создавать список, если input состоит из 6 правильных параметров")
    void convert_ShouldConvertSuccessfully_WhenArgumentIsCorrect() throws Exception {
        String input = "3.14,2.12,1.0,0.0,0.0,0.0";
        AffineParams expectedParams = AffineParams.create(
            3.14, 2.12, 1.0, 0.0, 0.0, 0.0
        );

        List<AffineParams> paramsList = converter.convert(input);

        assertEquals(1, paramsList.size(), "Размер списка не равен ожидаемому (1)");
        assertEquals(expectedParams, paramsList.getFirst());
    }

    @Test
    @DisplayName("Должен создавать список, если input состоит из нескольких групп правильных параметров")
    void convert_ShouldConvertSuccessfully_WhenArgumentsAreCorrect() throws Exception {
        String input = "3.14,2.12,1.0,0.0,0.0,0.0/0.12,1.12,1.5,2.0,3.4,5.3";
        AffineParams expectedParams1 = AffineParams.create(
            3.14, 2.12, 1.0, 0.0, 0.0, 0.0
        );
        AffineParams expectedParams2 = AffineParams.create(
            0.12, 1.12, 1.5, 2.0, 3.4, 5.3
        );

        List<AffineParams> paramsList = converter.convert(input);

        assertEquals(2, paramsList.size(), "Размер списка не равен ожидаемому (2)");
        assertEquals(expectedParams1, paramsList.getFirst());
        assertEquals(expectedParams2, paramsList.getLast());
    }

    @Test
    @DisplayName("Должен выбрасывать ошибку, если количество параметров не 6")
    void convert_ShouldThrowException_WhenIncorrectNumberOfArguments() {
        String input = "3.14,2.12,1.0,0.0,0.0";

        assertThrows(Exception.class, () -> converter.convert(input));
    }

    @Test
    @DisplayName("Должен выбрасывать ошибку, если количество параметров в одном из блоков не 6")
    void convert_ShouldThrowException_WhenIncorrectNumberOfArgumentsInOneBlock() {
        String input = "3.14,2.12,1.0,0.0,0.0,0.0/3.14,2.12,0.0,0.0,0.0";

        assertThrows(Exception.class, () -> converter.convert(input));
    }
}
