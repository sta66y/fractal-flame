package image;

import model.Histogram;

public class GammaCorrection {
    private static final double GAMMA = 4;
    private static final double INV_GAMMA = 1 / GAMMA;

    public double[][] apply(Histogram histogram, double[][] normalized) {
        int size = histogram.getSize();

        double[] normalizedRed = normalized[0];
        double[] normalizedGreen = normalized[1];
        double[] normalizedBlue = normalized[2];

        for (int i = 0; i < size; i++) {
            normalizedRed[i] = Math.pow(normalizedRed[i], INV_GAMMA);
            normalizedGreen[i] = Math.pow(normalizedGreen[i], INV_GAMMA);
            normalizedBlue[i] = Math.pow(normalizedBlue[i], INV_GAMMA);
        }

        return new double[][] {normalizedRed, normalizedGreen, normalizedBlue};
    }
}
