package image;

import model.Histogram;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LogCorrectionTest {

    private final LogCorrection logCorrection = new LogCorrection();

    @Test
    @DisplayName("Применяет логарифмическую коррекцию для hitCount > 0 и зануляет остальные")
    void apply_ShouldApplyLogAndZeroOthers() {
        Histogram histogram = mock(Histogram.class);
        when(histogram.getMaxHitCount()).thenReturn(4);
        when(histogram.getSize()).thenReturn(3);
        when(histogram.getHitCount(0)).thenReturn(1);
        when(histogram.getHitCount(1)).thenReturn(2);
        when(histogram.getHitCount(2)).thenReturn(0);

        double[][] normalized = {
            {1.0, 1.0, 1.0},
            {2.0, 2.0, 2.0},
            {3.0, 3.0, 3.0}
        };

        double logFactor0 = Math.log(1 + 1) / Math.log(1 + 4);
        double logFactor1 = Math.log(1 + 2) / Math.log(1 + 4);

        double[][] result = logCorrection.apply(histogram, normalized);

        assertArrayEquals(
            new double[]{1.0 * logFactor0, 1.0 * logFactor1, 0.0},
            result[0],
            1e-9
        );
        assertArrayEquals(
            new double[]{2.0 * logFactor0, 2.0 * logFactor1, 0.0},
            result[1],
            1e-9
        );
        assertArrayEquals(
            new double[]{3.0 * logFactor0, 3.0 * logFactor1, 0.0},
            result[2],
            1e-9
        );
    }
}
