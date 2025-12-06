package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.*;

public class HistogramTest {

    @Test
    @DisplayName("Должен корректно возвращать ширину, высоту и размер")
    void histogram_ShouldReturnCorrectDimensions_WhenCreated() {
        Histogram histogram = new Histogram(3, 2);

        assertEquals(3, histogram.getWidth());
        assertEquals(2, histogram.getHeight());
        assertEquals(6, histogram.getSize());
    }

    @Test
    @DisplayName("Должен корректно добавлять точки и обновлять суммы каналов и hitCount")
    void addPoint_ShouldUpdateSumsAndHitCount_WhenPointAdded() {
        Histogram histogram = new Histogram(2, 2);

        histogram.addPoint(0, 0, new Color(10, 20, 30));
        histogram.addPoint(1, 0, new Color(5, 15, 25));
        histogram.addPoint(0, 1, new Color(0, 0, 0));

        assertEquals(10, histogram.getRedSum().get(0));
        assertEquals(20, histogram.getGreenSum().get(0));
        assertEquals(30, histogram.getBlueSum().get(0));

        assertEquals(5, histogram.getRedSum().get(1));
        assertEquals(15, histogram.getGreenSum().get(1));
        assertEquals(25, histogram.getBlueSum().get(1));

        assertEquals(0, histogram.getRedSum().get(2));
        assertEquals(0, histogram.getGreenSum().get(2));
        assertEquals(0, histogram.getBlueSum().get(2));

        assertEquals(1, histogram.getHitCount(0));
        assertEquals(1, histogram.getHitCount(1));
        assertEquals(1, histogram.getHitCount(2));
        assertEquals(0, histogram.getHitCount(3));
    }

    @Test
    @DisplayName("Должен возвращать правильный maxHitCount")
    void getMaxHitCount_ShouldReturnMaxValue_WhenCalled() {
        Histogram histogram = new Histogram(2, 2);

        histogram.addPoint(0, 0, Color.BLACK);
        histogram.addPoint(0, 0, Color.BLACK);
        histogram.addPoint(1, 0, Color.BLACK);

        assertEquals(2, histogram.getMaxHitCount());
    }

    @Test
    @DisplayName("Должен возвращать правильный maxColor среди всех каналов")
    void getMaxColor_ShouldReturnMaxValue_WhenCalled() {
        Histogram histogram = new Histogram(2, 1);

        histogram.addPoint(0, 0, new Color(10, 20, 30));
        histogram.addPoint(1, 0, new Color(50, 40, 60));

        assertEquals(60, histogram.getMaxColor());
    }
}
