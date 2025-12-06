package image;

import model.Histogram;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GammaCorrectionTest {

    private final GammaCorrection gammaCorrection = new GammaCorrection();

    @Test
    @DisplayName("Должен корректно применять гамма-коррекцию к каждому каналу")
    void apply_ShouldCorrectlyApplyGamma_WhenInputIsValid() {
        Histogram histogram = mock(Histogram.class);
        when(histogram.getSize()).thenReturn(3);

        double[][] input = {
            {0.0, 0.5, 1.0},
            {0.2, 0.8, 0.4},
            {1.0, 0.0, 0.3}
        };

        double[][] result = gammaCorrection.apply(histogram, input);

        assertEquals(Math.pow(0.0, 0.25), result[0][0], 1e-9);
        assertEquals(Math.pow(0.5, 0.25), result[0][1], 1e-9);
        assertEquals(Math.pow(1.0, 0.25), result[0][2], 1e-9);

        assertEquals(Math.pow(0.2, 0.25), result[1][0], 1e-9);
        assertEquals(Math.pow(0.8, 0.25), result[1][1], 1e-9);
        assertEquals(Math.pow(0.4, 0.25), result[1][2], 1e-9);

        assertEquals(Math.pow(1.0, 0.25), result[2][0], 1e-9);
        assertEquals(Math.pow(0.0, 0.25), result[2][1], 1e-9);
        assertEquals(Math.pow(0.3, 0.25), result[2][2], 1e-9);
    }

    @Test
    @DisplayName("Должен правильно обрабатывать граничные значения 0 и 1")
    void apply_ShouldHandleEdgeValuesCorrectly_WhenInputHas0And1() {
        Histogram histogram = mock(Histogram.class);
        when(histogram.getSize()).thenReturn(3);

        double[][] input = {
            {0.0, 1.0, 0.5},
            {0.0, 1.0, 0.5},
            {0.0, 1.0, 0.5}
        };

        double[][] result = gammaCorrection.apply(histogram, input);

        assertEquals(0.0, result[0][0], 1e-9);
        assertEquals(1.0, result[0][1], 1e-9);
        assertEquals(Math.pow(0.5, 0.25), result[0][2], 1e-9);
    }

    @Test
    @DisplayName("Должен корректно работать при нулевом размере массива")
    void apply_ShouldWorkWithZeroSize_WhenInputIsEmpty() {
        Histogram histogram = mock(Histogram.class);
        when(histogram.getSize()).thenReturn(0);

        double[][] input = {
            {},
            {},
            {}
        };

        double[][] result = gammaCorrection.apply(histogram, input);

        assertEquals(0, result[0].length);
        assertEquals(0, result[1].length);
        assertEquals(0, result[2].length);
    }
}
