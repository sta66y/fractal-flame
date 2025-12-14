package render;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import render.transformation.Transformation;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BoundsCalculatorTest {

    @Mock
    private TransformationSelector transformationSelector;

    @Mock
    private Transformation transformation;

    @Mock
    private SymmetryTransformer symmetryTransformer;

    @Test
    @DisplayName("Должен корректно вычислять границы фрактала")
    void calculateBounds_ShouldCalculateCorrectBounds() {
        Random fixedRandom = new Random(1);
        when(symmetryTransformer.getSymmetryLevel()).thenReturn(1);
        when(symmetryTransformer.applySymmetry(anyDouble(), anyDouble()))
            .thenReturn(new double[][]{{1.0, 2.0}});
        when(transformationSelector.getRandomTransformation(fixedRandom))
            .thenReturn(transformation);
        when(transformation.apply(anyDouble(), anyDouble()))
            .thenReturn(new double[]{1.0, 2.0});

        BoundsCalculator calculator = new BoundsCalculator(
            transformationSelector, fixedRandom, symmetryTransformer
        );

        double[] bounds = calculator.calculateBounds();

        assertEquals(4, bounds.length);
        assertTrue(bounds[0] < 1.0);
        assertTrue(bounds[1] < 2.0);
        assertTrue(bounds[2] > 1.0);
        assertTrue(bounds[3] > 2.0);
    }

    @Test
    @DisplayName("Должен добавлять отступы к границам")
    void calculateBounds_ShouldAddPadding() {
        Random fixedRandom = new Random(1);
        when(symmetryTransformer.getSymmetryLevel()).thenReturn(1);
        when(symmetryTransformer.applySymmetry(anyDouble(), anyDouble()))
            .thenReturn(new double[][]{{0.0, 0.0}, {1.0, 1.0}});
        when(transformationSelector.getRandomTransformation(fixedRandom))
            .thenReturn(transformation);
        when(transformation.apply(anyDouble(), anyDouble()))
            .thenReturn(new double[]{0.5, 0.5});

        BoundsCalculator calculator = new BoundsCalculator(
            transformationSelector, fixedRandom, symmetryTransformer
        );

        double[] bounds = calculator.calculateBounds();

        assertTrue(bounds[0] < 0.0);
        assertTrue(bounds[1] < 0.0);
        assertTrue(bounds[2] > 1.0);
        assertTrue(bounds[3] > 1.0);
    }
}
