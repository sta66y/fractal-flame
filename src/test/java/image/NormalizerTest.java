package image;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.concurrent.atomic.AtomicLongArray;
import model.Histogram;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NormalizerTest {

    private final Normalizer normalizer = new Normalizer();

    @Test
    @DisplayName("Должен корректно нормализовать массивы цветов")
    void normalize_ShouldReturnNormalizedArrays_WhenCalled() {
        Histogram histogram = mock(Histogram.class);
        int size = 3;

        AtomicLongArray red = new AtomicLongArray(new long[] {10, 20, 30});
        AtomicLongArray green = new AtomicLongArray(new long[] {40, 50, 60});
        AtomicLongArray blue = new AtomicLongArray(new long[] {70, 80, 90});

        when(histogram.getSize()).thenReturn(size);
        when(histogram.getRedSum()).thenReturn(red);
        when(histogram.getGreenSum()).thenReturn(green);
        when(histogram.getBlueSum()).thenReturn(blue);
        when(histogram.getMaxColor()).thenReturn(100L);

        double[][] result = normalizer.normalize(histogram);

        assertArrayEquals(new double[] {0.1, 0.2, 0.3}, result[0], 1e-9);
        assertArrayEquals(new double[] {0.4, 0.5, 0.6}, result[1], 1e-9);
        assertArrayEquals(new double[] {0.7, 0.8, 0.9}, result[2], 1e-9);
    }

    @Test
    @DisplayName("Должен работать с нулевыми значениями")
    void normalize_ShouldHandleZeroValues_WhenCalled() {
        Histogram histogram = mock(Histogram.class);
        int size = 2;

        AtomicLongArray red = new AtomicLongArray(new long[] {0, 0});
        AtomicLongArray green = new AtomicLongArray(new long[] {0, 0});
        AtomicLongArray blue = new AtomicLongArray(new long[] {0, 0});

        when(histogram.getSize()).thenReturn(size);
        when(histogram.getRedSum()).thenReturn(red);
        when(histogram.getGreenSum()).thenReturn(green);
        when(histogram.getBlueSum()).thenReturn(blue);
        when(histogram.getMaxColor()).thenReturn(0L);

        double[][] result = normalizer.normalize(histogram);

        assertArrayEquals(new double[] {0.0, 0.0}, result[0], 1e-9);
        assertArrayEquals(new double[] {0.0, 0.0}, result[1], 1e-9);
        assertArrayEquals(new double[] {0.0, 0.0}, result[2], 1e-9);
    }
}
