package model;

import java.awt.Color;

public class Histogram {
    private final int weight;
    private final int height;

    private final long[] greenSum;
    private final long[] redSum;
    private final long[] blueSum;

    public Histogram(int weight, int height) {
        this.weight = weight;
        this.height = height;

        int size = weight * height;

        greenSum = new long[size];
        redSum = new long[size];
        blueSum = new long[size];
    }

    public void addPoint(int y, int x, Color color) {
        int index = y * weight + x;

        greenSum[index] += color.getGreen();
        redSum[index] += color.getRed();
        blueSum[index] += color.getBlue();
    }
}
