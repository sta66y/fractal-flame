package render;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import render.transformation.Transformation;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransformationSelectorTest {

    @Mock
    private Transformation transformation1;

    @Mock
    private Transformation transformation2;

    @Mock
    private Transformation transformation3;

    @Test
    @DisplayName("Должен создаваться с переданными трансформациями")
    void constructor_ShouldInitializeWithTransformations() {
        when(transformation1.getWeight()).thenReturn(1.0);

        List<Transformation> transformations = List.of(transformation1);
        TransformationSelector selector = new TransformationSelector(transformations);

        assertNotNull(selector);
    }

    @Test
    @DisplayName("Должен выбирать единственную трансформацию")
    void getRandomTransformation_ShouldReturnSingleTransformation() {
        when(transformation1.getWeight()).thenReturn(1.0);

        List<Transformation> transformations = List.of(transformation1);
        TransformationSelector selector = new TransformationSelector(transformations);
        Random random = new Random(12345);

        Transformation result = selector.getRandomTransformation(random);

        assertEquals(transformation1, result);
        verify(transformation1).getWeight();
    }

    @Test
    @DisplayName("Должен обрабатывать нулевые и отрицательные веса")
    void constructor_ShouldHandleZeroAndNegativeWeights() {
        when(transformation1.getWeight()).thenReturn(0.0);
        when(transformation2.getWeight()).thenReturn(-0.5);
        when(transformation3.getWeight()).thenReturn(1.0);

        List<Transformation> transformations = List.of(transformation1, transformation2, transformation3);
        TransformationSelector selector = new TransformationSelector(transformations);

        Random random = new Random(12345);

        int trials = 1000;
        for (int i = 0; i < trials; i++) {
            Transformation result = selector.getRandomTransformation(new Random(i));
            assertEquals(transformation3, result);
        }
    }


    @Test
    @DisplayName("Должен выбирать трансформацию при случайном значении 0")
    void getRandomTransformation_ShouldSelectTransformationForZeroRandom() {
        when(transformation1.getWeight()).thenReturn(0.5);
        when(transformation2.getWeight()).thenReturn(0.5);

        List<Transformation> transformations = List.of(transformation1, transformation2);
        TransformationSelector selector = new TransformationSelector(transformations);

        Random mockRandom = mock(Random.class);
        when(mockRandom.nextDouble()).thenReturn(0.0);

        Transformation result = selector.getRandomTransformation(mockRandom);

        assertEquals(transformation1, result);
    }

    @Test
    @DisplayName("Должен выбирать трансформацию при случайном значении близком к максимуму")
    void getRandomTransformation_ShouldSelectTransformationForMaxRandom() {
        when(transformation1.getWeight()).thenReturn(0.3);
        when(transformation2.getWeight()).thenReturn(0.7);

        List<Transformation> transformations = List.of(transformation1, transformation2);
        TransformationSelector selector = new TransformationSelector(transformations);

        Random mockRandom = mock(Random.class);
        when(mockRandom.nextDouble()).thenReturn(0.999);

        Transformation result = selector.getRandomTransformation(mockRandom);

        assertEquals(transformation2, result);
    }
}
