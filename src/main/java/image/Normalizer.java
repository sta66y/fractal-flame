package image;

import model.Histogram;
import java.util.concurrent.atomic.AtomicLongArray;

public class Normalizer {
    public double[][] normalize(Histogram histogram) {
        int size = histogram.getSize();

        AtomicLongArray red = histogram.getRedSum();
        AtomicLongArray green = histogram.getGreenSum();
        AtomicLongArray blue = histogram.getBlueSum();

        double[] normalizedRed = new double[size];
        double[] normalizedGreen = new double[size];
        double[] normalizedBlue = new double[size];

        long maxColor = histogram.getMaxColor();
        if (maxColor == 0) maxColor = 1;

        for (int i = 0; i < size; i++) {
            normalizedRed[i] = (double) red.get(i) / maxColor;
            normalizedGreen[i] = (double) green.get(i) / maxColor;
            normalizedBlue[i] = (double) blue.get(i) / maxColor;
        }

        return new double[][] {normalizedRed, normalizedGreen, normalizedBlue};
    }
}
