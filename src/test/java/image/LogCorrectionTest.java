package image;

import model.Histogram;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

public class LogCorrectionTest {

    private final LogCorrection logCorrection = new LogCorrection();

    @Test
    @DisplayName("Должен корректно применять логарифмическую коррекцию для ненулевых hitCount")
    void apply_ShouldCorrectLog_WhenHitCountPositive() {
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

        assertArrayEquals(new double[]{1.0 * logFactor0, 1.0 * logFactor1, 1.0}, result[0]);
        assertArrayEquals(new double[]{2.0 * logFactor0, 2.0 * logFactor1, 2.0}, result[1]);
        assertArrayEquals(new double[]{3.0 * logFactor0, 3.0 * logFactor1, 3.0}, result[2]);
    }

    @Test
    @DisplayName("Должен оставлять пиксели без попаданий без изменений")
    void apply_ShouldLeaveZeroHitCountUnchanged() {
        Histogram histogram = mock(Histogram.class);
        when(histogram.getMaxHitCount()).thenReturn(5);
        when(histogram.getSize()).thenReturn(2);
        when(histogram.getHitCount(0)).thenReturn(0);
        when(histogram.getHitCount(1)).thenReturn(0);

        double[][] normalized = {
            {0.5, 1.0},
            {0.2, 0.4},
            {0.1, 0.3}
        };

        double[][] result = logCorrection.apply(histogram, normalized);

        assertArrayEquals(normalized[0], result[0]);
        assertArrayEquals(normalized[1], result[1]);
        assertArrayEquals(normalized[2], result[2]);
    }
}
