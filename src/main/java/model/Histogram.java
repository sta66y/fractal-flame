package model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.awt.Color;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.stream.Stream;

public class Histogram {
    private static final Logger logger = LogManager.getLogger(Histogram.class);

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
        redSum.addAndGet(index, color.getGreen());
        blueSum.addAndGet(index, color.getGreen());

        hitCount.incrementAndGet(index);
    }

    public int getMaxHitCount() {
        int max = 0;
        for (int i = 0; i < hitCount.length(); i++) {
            int current = hitCount.get(i);
            if (current > max) max = current;
        }
        return max;
    }

    public int getHitCount(int index) {
        return hitCount.get(index);
    }

    public long getMaxColor() {
        long max = 0;
        for (int i = 0; i < redSum.length(); i++) {
            max = Math.max(max, redSum.get(i));
            max = Math.max(max, greenSum.get(i));
            max = Math.max(max, blueSum.get(i));
        }
        return max;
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
