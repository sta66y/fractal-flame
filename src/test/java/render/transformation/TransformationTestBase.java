package render.transformation;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

import java.awt.Color;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TransformationTestBase {

    @Test
    @DisplayName("LinearTransformation: должно возвращать координаты без изменений")
    void linearTransformation_Correctness() {
        AffineTransformation mockAffine = mock(AffineTransformation.class);
        when(mockAffine.apply(2, -3)).thenReturn(new double[] {2, -3});

        LinearTransformation t = new LinearTransformation(1.0, Color.RED, mockAffine);
        double[] result = t.apply(2, -3);
        assertArrayEquals(new double[] {2, -3}, result, 1e-9);

        verify(mockAffine).apply(2, -3);
    }

    @Test
    @DisplayName("SinusoidalTransformation: должно правильно применять синус")
    void sinusoidalTransformation_Correctness() {
        AffineTransformation mockAffine = mock(AffineTransformation.class);
        when(mockAffine.apply(Math.PI / 2, Math.PI)).thenReturn(new double[] {Math.PI / 2, Math.PI});

        SinusoidalTransformation t = new SinusoidalTransformation(1.0, Color.BLUE, mockAffine);
        double[] result = t.apply(Math.PI / 2, Math.PI);
        assertArrayEquals(new double[] {Math.sin(Math.PI / 2), Math.sin(Math.PI)}, result, 1e-9);

        verify(mockAffine).apply(Math.PI / 2, Math.PI);
    }

    @Test
    @DisplayName("PolarTransformation: должно корректно вычислять полярные координаты")
    void polarTransformation_Correctness() {
        AffineTransformation mockAffine = mock(AffineTransformation.class);
        when(mockAffine.apply(1, 0)).thenReturn(new double[] {1, 0});

        PolarTransformation t = new PolarTransformation(1.0, Color.GREEN, mockAffine);
        double[] result = t.apply(1, 0);
        double expectedX = 0 / Math.PI; // 0
        double expectedY = Math.sqrt(1 * 1 + 0 * 0) - 1; // 0
        assertArrayEquals(new double[] {expectedX, expectedY}, result, 1e-9);

        verify(mockAffine).apply(1, 0);
    }

    @Test
    @DisplayName("HeartTransformation: должно правильно применять формулу сердца")
    void heartTransformation_Correctness() {
        AffineTransformation mockAffine = mock(AffineTransformation.class);
        when(mockAffine.apply(1, 0)).thenReturn(new double[] {1, 0});

        HeartTransformation t = new HeartTransformation(1.0, Color.MAGENTA, mockAffine);
        double[] result = t.apply(1, 0);

        double sqrt = Math.sqrt(1 * 1 + 0 * 0); // 1
        double multiply = sqrt * Math.atan2(0, 1); // 0
        double expectedX = sqrt * Math.sin(multiply); // 0
        double expectedY = -sqrt * Math.cos(multiply); // -1
        assertArrayEquals(new double[] {expectedX, expectedY}, result, 1e-9);

        verify(mockAffine).apply(1, 0);
    }

    @Test
    @DisplayName("HorseshoeTransformation: должно правильно вычислять преобразование подковы")
    void horseshoeTransformation_Correctness() {
        AffineTransformation mockAffine = mock(AffineTransformation.class);
        when(mockAffine.apply(1, 1)).thenReturn(new double[] {1, 1});

        HorseshoeTransformation t = new HorseshoeTransformation(1.0, Color.ORANGE, mockAffine);
        double[] result = t.apply(1, 1);

        double sqrt = Math.sqrt(1 * 1 + 1 * 1); // sqrt(2)
        double expectedX = (1 - 1) * (1 + 1) / sqrt; // 0
        double expectedY = (2 * 1 * 1) / sqrt; // sqrt(2)
        assertArrayEquals(new double[] {expectedX, expectedY}, result, 1e-9);

        verify(mockAffine).apply(1, 1);
    }

    @Test
    @DisplayName("SwirlTransformation: должно правильно применять закручивание")
    void swirlTransformation_Correctness() {
        AffineTransformation mockAffine = mock(AffineTransformation.class);
        when(mockAffine.apply(1, 0)).thenReturn(new double[] {1, 0});

        SwirlTransformation t = new SwirlTransformation(1.0, Color.RED, mockAffine);
        double[] result = t.apply(1, 0);

        double r = Math.sqrt(1 * 1 + 0 * 0);
        double theta = Math.atan2(0, 1);
        double newTheta = theta + 1.0 * r;
        double expectedX = r * Math.cos(newTheta);
        double expectedY = r * Math.sin(newTheta);

        assertArrayEquals(new double[] {expectedX, expectedY}, result, 1e-9);
        verify(mockAffine).apply(1, 0);
    }
}
