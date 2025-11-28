package model;

import java.awt.Color;
import java.util.Arrays;

public class Histogram {
    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    private final int weight;
    private final int height;

    private long[] greenSum;
    private long[] redSum;
    private long[] blueSum;

    private final int[] hitCount;

    public Histogram(int weight, int height) {
        this.weight = weight;
        this.height = height;

        int size = getSize();

        greenSum = new long[size];
        redSum = new long[size];
        blueSum = new long[size];

        hitCount = new int[size];
    }

    public void addPoint(int y, int x, Color color) {
        int index = y * weight + x;

        greenSum[index] += color.getGreen();
        redSum[index] += color.getRed();
        blueSum[index] += color.getBlue();

        hitCount[index]++;
    }

    public int getMaxHitCount() {
        return Arrays.stream(hitCount).max().getAsInt();
    }

    public long getGreenSum(int index) {
        return greenSum[index];
    }

    public void setGreenSum(int index, long value) {
        greenSum[index] = value;
    }

    public long getRedSum(int index) {
        return redSum[index];
    }

    public void setRedSum(int index, long value) {
        redSum[index] = value;
    }

    public long getBlueSum(int index) {
        return blueSum[index];
    }

    public void setBlueSum(int index, long value) {
        blueSum[index] = value;
    }

    public int getHitCount(int index) {
        return hitCount[index];
    }
    public int getSize() {
        return height * weight;
    }
}
