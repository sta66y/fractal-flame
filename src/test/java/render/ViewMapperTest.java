package render;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ViewMapperTest {

    @Test
    @DisplayName("Должен корректно определять точки внутри view")
    void isPointInView_ShouldReturnTrueForPointsInside() {
        ViewMapper mapper = new ViewMapper(-2, -2, 2, 2);

        assertTrue(mapper.isPointInView(0, 0));
        assertTrue(mapper.isPointInView(-1, 1));
        assertTrue(mapper.isPointInView(1.5, -1.5));
    }

    @Test
    @DisplayName("Должен корректно определять точки вне view")
    void isPointInView_ShouldReturnFalseForPointsOutside() {
        ViewMapper mapper = new ViewMapper(-1, -1, 1, 1);

        assertFalse(mapper.isPointInView(2, 0));
        assertFalse(mapper.isPointInView(0, 2));
        assertFalse(mapper.isPointInView(-2, -2));
    }

    @Test
    @DisplayName("Должен правильно преобразовывать координаты в пиксели")
    void getPixelCoordinates_ShouldConvertCorrectly() {
        ViewMapper mapper = new ViewMapper(-2, -2, 2, 2);
        int[] coords = mapper.getPixelCoordinates(0, 0, 800, 600);

        assertEquals(400, coords[0]);
        assertEquals(300, coords[1]);
    }

    @Test
    @DisplayName("Должен обрезать координаты за границами изображения")
    void getPixelCoordinates_ShouldClampToImageBounds() {
        ViewMapper mapper = new ViewMapper(-1, -1, 1, 1);

        int[] coords = mapper.getPixelCoordinates(10, 10, 100, 100);

        assertEquals(99, coords[0]);
        assertEquals(0, coords[1]);
    }
}
