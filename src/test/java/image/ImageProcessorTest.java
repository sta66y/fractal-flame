package image;

import model.Histogram;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

public class ImageProcessorTest {

    @Test
    @DisplayName("Должен корректно обрабатывать изображение")
    void correctImage_ShouldReturnGammaCorrectedArray_WhenCalled() {
        Histogram histogram = mock(Histogram.class);

        Normalizer normalizer = mock(Normalizer.class);
        LogCorrection logCorrection = mock(LogCorrection.class);
        GammaCorrection gammaCorrection = mock(GammaCorrection.class);

        double[][] normalizedArray = {{0.1}, {0.2}, {0.3}};
        double[][] logArray = {{0.15}, {0.25}, {0.35}};
        double[][] gammaArray = {{0.2}, {0.3}, {0.4}};

        when(normalizer.normalize(histogram)).thenReturn(normalizedArray);
        when(logCorrection.apply(histogram, normalizedArray)).thenReturn(logArray);
        when(gammaCorrection.apply(histogram, logArray)).thenReturn(gammaArray);

        ImageProcessor processor = new ImageProcessor(normalizer, logCorrection, gammaCorrection);

        double[][] result = processor.correctImage(histogram);

        assertArrayEquals(gammaArray, result, "Результат должен быть массивом после гамма-коррекции");

        verify(normalizer, times(1)).normalize(histogram);
        verify(logCorrection, times(1)).apply(histogram, normalizedArray);
        verify(gammaCorrection, times(1)).apply(histogram, logArray);
    }
}
