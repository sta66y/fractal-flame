package image;

import model.Histogram;

public class Normalizer {
    public double[][] normalize(Histogram histogram) {
        int size = histogram.getSize();

        long[] red = histogram.getRedSum();
        long[] green = histogram.getGreenSum();
        long[] blue = histogram.getBlueSum();

        double[] normalizedRed = new double[size];
        double[] normalizedGreen = new double[size];
        double[] normalizedBlue = new double[size];

        long maxColor = histogram.getMaxColor();

        for (int i = 0; i < size; i++) {
            normalizedRed[i] = (double) red[i] / maxColor;
            normalizedGreen[i] = (double) green[i] / maxColor;
            normalizedBlue[i] = (double) blue[i] / maxColor;
        }

        return new double[][] {normalizedRed, normalizedGreen, normalizedBlue};
    }
}
