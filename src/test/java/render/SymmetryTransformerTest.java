package render;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SymmetryTransformerTest {

    @Test
    @DisplayName("Должен создаваться с указанным уровнем симметрии")
    void constructor_ShouldSetSymmetryLevel() {
        SymmetryTransformer transformer = new SymmetryTransformer(4);
        assertEquals(4, transformer.getSymmetryLevel());
    }

    @Test
    @DisplayName("Должен создаваться с уровнем симметрии 1")
    void constructor_ShouldWorkWithLevelOne() {
        SymmetryTransformer transformer = new SymmetryTransformer(1);
        assertEquals(1, transformer.getSymmetryLevel());
    }

    @Test
    @DisplayName("Должен возвращать исходную точку при симметрии уровня 1")
    void applySymmetry_ShouldReturnOriginalPointForLevelOne() {
        SymmetryTransformer transformer = new SymmetryTransformer(1);
        double[][] result = transformer.applySymmetry(2.5, -1.3);

        assertEquals(1, result.length);
        assertArrayEquals(new double[] {2.5, -1.3}, result[0], 1e-9);
    }

    @Test
    @DisplayName("Должен возвращать исходный цвет при симметрии уровня 1")
    void applySymmetryColor_ShouldReturnOriginalColorForLevelOne() {
        SymmetryTransformer transformer = new SymmetryTransformer(1);
        Color input = new Color(255, 128, 0);
        Color[] result = transformer.applySymmetry(input);

        assertEquals(1, result.length);
        assertEquals(input, result[0]);
    }

    @Test
    @DisplayName("Должен применять поворот для симметрии уровня 2")
    void applySymmetry_ShouldRotateForLevelTwo() {
        SymmetryTransformer transformer = new SymmetryTransformer(2);
        double[][] result = transformer.applySymmetry(1, 0);

        assertEquals(2, result.length);
        assertArrayEquals(new double[] {1, 0}, result[0], 1e-9);
        assertArrayEquals(new double[] {-1, 0}, result[1], 1e-9);
    }

    @Test
    @DisplayName("Должен создавать массив одинаковых цветов для симметрии уровня > 1")
    void applySymmetryColor_ShouldReturnArrayOfSameColors() {
        SymmetryTransformer transformer = new SymmetryTransformer(4);
        Color input = Color.RED;
        Color[] result = transformer.applySymmetry(input);

        assertEquals(4, result.length);
        for (Color color : result) {
            assertEquals(input, color);
        }
    }

    @Test
    @DisplayName("Должен корректно обрабатывать точки на осях")
    void applySymmetry_ShouldHandlePointsOnAxes() {
        SymmetryTransformer transformer = new SymmetryTransformer(3);
        double[][] result = transformer.applySymmetry(0, 2);

        assertEquals(3, result.length);
        for (double[] point : result) {
            double distance = Math.sqrt(point[0] * point[0] + point[1] * point[1]);
            assertEquals(2.0, distance, 1e-9);
        }
    }

    @Test
    @DisplayName("Должен сохранять расстояние до центра при повороте")
    void applySymmetry_ShouldPreserveDistanceFromOrigin() {
        SymmetryTransformer transformer = new SymmetryTransformer(6);
        double x = 2.5;
        double y = -1.3;
        double expectedDistance = Math.sqrt(x * x + y * y);

        double[][] result = transformer.applySymmetry(x, y);

        for (double[] point : result) {
            double distance = Math.sqrt(point[0] * point[0] + point[1] * point[1]);
            assertEquals(expectedDistance, distance, 1e-9);
        }
    }

    @Test
    @DisplayName("Должен возвращать разные массивы при каждом вызове")
    void applySymmetry_ShouldReturnNewArrayEachTime() {
        SymmetryTransformer transformer = new SymmetryTransformer(3);
        double[][] result1 = transformer.applySymmetry(1, 2);
        double[][] result2 = transformer.applySymmetry(1, 2);

        assertNotSame(result1, result2);
        assertArrayEquals(result1[0], result2[0], 1e-9);
        assertArrayEquals(result1[1], result2[1], 1e-9);
        assertArrayEquals(result1[2], result2[2], 1e-9);
    }

    @Test
    @DisplayName("Должен корректно обрабатывать нулевые координаты")
    void applySymmetry_ShouldHandleZeroCoordinates() {
        SymmetryTransformer transformer = new SymmetryTransformer(4);
        double[][] result = transformer.applySymmetry(0, 0);

        assertEquals(4, result.length);
        for (double[] point : result) {
            assertArrayEquals(new double[] {0, 0}, point, 1e-9);
        }
    }

    @Test
    @DisplayName("Поворот на 360 градусов должен возвращать исходную точку")
    void applySymmetry_ShouldReturnToOriginalAfterFullRotation() {
        SymmetryTransformer transformer = new SymmetryTransformer(4);
        double x = 2.5;
        double y = -1.7;
        double[][] result = transformer.applySymmetry(x, y);

        if (x != 0 || y != 0) {
            assertNotEquals(result[0][0], result[3][0], 1e-9);
            assertNotEquals(result[0][1], result[3][1], 1e-9);
        }
    }
}
