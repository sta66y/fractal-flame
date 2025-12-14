package render.transformation;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import model.AffineParams;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AffineTransformationTest {

    @Test
    @DisplayName("Должен корректно применять аффинное преобразование к точке")
    void apply_ShouldTransformPointCorrectly_WhenAffineParamsGiven() {
        AffineParams params = AffineParams.create(1, 2, 3, 4, 5, 6);
        AffineTransformation transformation = new AffineTransformation(params);

        double[] result = transformation.apply(1, 1);

        assertArrayEquals(new double[] {6.0, 15.0}, result);
    }

    @Test
    @DisplayName("Должен работать с нулевыми параметрами и точкой")
    void apply_ShouldReturnZero_WhenParamsAndPointAreZero() {
        AffineParams params = AffineParams.create(0, 0, 0, 0, 0, 0);
        AffineTransformation transformation = new AffineTransformation(params);

        double[] result = transformation.apply(0, 0);

        assertArrayEquals(new double[] {0.0, 0.0}, result);
    }

    @Test
    @DisplayName("Должен корректно работать с отрицательными координатами и параметрами")
    void apply_ShouldWorkWithNegativeValues() {
        AffineParams params = AffineParams.create(-1, 2, -3, 4, -5, 6);
        AffineTransformation transformation = new AffineTransformation(params);

        double[] result = transformation.apply(-2, 3);

        assertArrayEquals(new double[] {5.0, -17.0}, result);
    }
}
