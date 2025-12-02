package model;

import java.awt.Color;
import java.util.Arrays;
import java.util.stream.Stream;

public class Histogram {
    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    private final int width;
    private final int height;

    private long[] greenSum;
    private long[] redSum;
    private long[] blueSum;

    private final int[] hitCount;

    public Histogram(int width, int height) {
        this.width = width;
        this.height = height;

        int size = getSize();

        greenSum = new long[size];
        redSum = new long[size];
        blueSum = new long[size];

        hitCount = new int[size];
    }

    public void addPoint(int x, int y, Color color) {
        int index = y * width + x;

        greenSum[index] += color.getGreen();
        redSum[index] += color.getRed();
        blueSum[index] += color.getBlue();

        hitCount[index]++;
    }

    public int getMaxHitCount() {
        return Arrays.stream(hitCount).max().getAsInt();
    }

    public int getHitCount(int index) {
        return hitCount[index];
    }

    public long getMaxColor() {
        return Stream.of(redSum, greenSum, blueSum)
            .flatMapToLong(Arrays::stream)
            .max()
            .orElse(0);
    }

    public int getSize() {
        return height * width;
    }

    public long[] getGreenSum() {
        return greenSum;
    }

    public long[] getRedSum() {
        return redSum;
    }

    public long[] getBlueSum() {
        return blueSum;
    }
}
