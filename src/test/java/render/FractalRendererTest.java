package render;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import render.transformation.Transformation;
import model.Histogram;

import java.awt.Color;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FractalRendererTest {

    @Mock
    private TransformationSelector transformationSelector;

    @Mock
    private ViewMapper viewMapper;

    @Mock
    private SymmetryTransformer symmetryTransformer;

    @Mock
    private Transformation transformation;

    @Mock
    private Histogram histogram;

    @Test
    @DisplayName("Должен корректно создавать потоки")
    void createThreads_ShouldCreateCorrectNumberOfThreads() {
        FractalRenderer renderer = new FractalRenderer(
            transformationSelector, viewMapper, symmetryTransformer, 12345
        );

        List<Thread> threads = renderer.createThreads(histogram, 10000, 4);

        assertEquals(4, threads.size());
    }

    @Test
    @DisplayName("Должен корректно добавлять точки в гистограмму")
    void render_ShouldAddPointsToHistogram() throws InterruptedException {
        when(histogram.getWidth()).thenReturn(800);
        when(histogram.getHeight()).thenReturn(600);
        when(transformationSelector.getRandomTransformation(any(Random.class)))
            .thenReturn(transformation);
        when(transformation.apply(anyDouble(), anyDouble()))
            .thenReturn(new double[]{0.0, 0.0});
        when(transformation.getColor()).thenReturn(Color.RED);
        when(symmetryTransformer.applySymmetry(0.0, 0.0))
            .thenReturn(new double[][]{{0.0, 0.0}});
        when(symmetryTransformer.applySymmetry(Color.RED))
            .thenReturn(new Color[]{Color.RED});
        when(viewMapper.isPointInView(0.0, 0.0)).thenReturn(true);
        when(viewMapper.getPixelCoordinates(0.0, 0.0, 800, 600))
            .thenReturn(new int[]{400, 300});

        FractalRenderer renderer = new FractalRenderer(
            transformationSelector, viewMapper, symmetryTransformer, 12345
        );

        List<Thread> threads = renderer.createThreads(histogram, 10, 1);
        threads.get(0).start();
        threads.get(0).join();

        verify(histogram, atLeastOnce()).addPoint(anyInt(), anyInt(), any(Color.class));
    }

    @Test
    @DisplayName("Должен учитывать симметрию при рендеринге")
    void render_ShouldApplySymmetry() throws InterruptedException {
        when(histogram.getWidth()).thenReturn(800);
        when(histogram.getHeight()).thenReturn(600);
        when(transformationSelector.getRandomTransformation(any(Random.class)))
            .thenReturn(transformation);
        when(transformation.apply(anyDouble(), anyDouble()))
            .thenReturn(new double[]{1.0, 0.0});
        when(transformation.getColor()).thenReturn(Color.BLUE);
        when(symmetryTransformer.applySymmetry(1.0, 0.0))
            .thenReturn(new double[][]{{1.0, 0.0}, {-1.0, 0.0}});
        when(symmetryTransformer.applySymmetry(Color.BLUE))
            .thenReturn(new Color[]{Color.BLUE, Color.BLUE});
        when(viewMapper.isPointInView(anyDouble(), anyDouble())).thenReturn(true);
        when(viewMapper.getPixelCoordinates(anyDouble(), anyDouble(), anyInt(), anyInt()))
            .thenReturn(new int[]{400, 300});

        FractalRenderer renderer = new FractalRenderer(
            transformationSelector, viewMapper, symmetryTransformer, 12345
        );

        List<Thread> threads = renderer.createThreads(histogram, 5, 1);
        threads.get(0).start();
        threads.get(0).join();

        verify(histogram, atLeast(2)).addPoint(anyInt(), anyInt(), any(Color.class));
    }

    @Test
    @DisplayName("Должен пропускать точки вне view")
    void render_ShouldSkipPointsOutsideView() throws InterruptedException {
        when(histogram.getWidth()).thenReturn(800);
        when(histogram.getHeight()).thenReturn(600);
        when(transformationSelector.getRandomTransformation(any(Random.class)))
            .thenReturn(transformation);
        when(transformation.apply(anyDouble(), anyDouble()))
            .thenReturn(new double[]{100.0, 100.0});
        when(transformation.getColor()).thenReturn(Color.GREEN);
        when(symmetryTransformer.applySymmetry(100.0, 100.0))
            .thenReturn(new double[][]{{100.0, 100.0}});
        when(symmetryTransformer.applySymmetry(Color.GREEN))
            .thenReturn(new Color[]{Color.GREEN});
        when(viewMapper.isPointInView(100.0, 100.0)).thenReturn(false);

        FractalRenderer renderer = new FractalRenderer(
            transformationSelector, viewMapper, symmetryTransformer, 12345
        );

        List<Thread> threads = renderer.createThreads(histogram, 5, 1);
        threads.get(0).start();
        threads.get(0).join();

        verify(histogram, never()).addPoint(anyInt(), anyInt(), any(Color.class));
    }
}
