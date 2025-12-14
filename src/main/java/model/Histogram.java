package model;

import java.awt.Color;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;

/**
 * Гистограмма для накопления цветовых данных фрактала.
 * Потокобезопасна благодаря Atomic массивам.
 */
public class Histogram {

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    private final int width;
    private final int height;

    private final AtomicLongArray greenSum;
    private final AtomicLongArray redSum;
    private final AtomicLongArray blueSum;

    private final AtomicIntegerArray hitCount;

    private int maxHitCount = 0;
    private long maxColor = 0;

    public Histogram(int width, int height) {
        this.width = width;
        this.height = height;

        int size = getSize();

        greenSum = new AtomicLongArray(size);
        redSum = new AtomicLongArray(size);
        blueSum = new AtomicLongArray(size);

        hitCount = new AtomicIntegerArray(size);
    }

    public void addPoint(int x, int y, Color color) {
        int index = y * width + x;

        greenSum.addAndGet(index, color.getGreen());
        redSum.addAndGet(index, color.getRed());
        blueSum.addAndGet(index, color.getBlue());

        hitCount.incrementAndGet(index);
    }

    public int getMaxHitCount() {
        if (maxHitCount != 0) return maxHitCount;

        for (int i = 0; i < hitCount.length(); i++) {
            int current = hitCount.get(i);
            if (current > maxHitCount) maxHitCount = current;
        }
        return maxHitCount;
    }

    public int getHitCount(int index) {
        return hitCount.get(index);
    }

    public long getMaxColor() {
        if (maxColor != 0) return maxColor;

        for (int i = 0; i < redSum.length(); i++) {
            maxColor = Math.max(maxColor, redSum.get(i));
            maxColor = Math.max(maxColor, greenSum.get(i));
            maxColor = Math.max(maxColor, blueSum.get(i));
        }
        return maxColor;
    }

    public int getSize() {
        return height * width;
    }

    public AtomicLongArray getGreenSum() {
        return greenSum;
    }

    public AtomicLongArray getRedSum() {
        return redSum;
    }

    public AtomicLongArray getBlueSum() {
        return blueSum;
    }
}
