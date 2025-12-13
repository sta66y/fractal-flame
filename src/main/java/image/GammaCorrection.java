package image;

public class GammaCorrection {
    private static final double GAMMA = 2.2;
    private static final double INV_GAMMA = 1.0 / GAMMA;

    public double[][] apply(double[][] normalized) {
        double[] inR = normalized[0];
        double[] inG = normalized[1];
        double[] inB = normalized[2];

        int size = inR.length;

        double[] outR = new double[size];
        double[] outG = new double[size];
        double[] outB = new double[size];

        for (int i = 0; i < size; i++) {
            outR[i] = Math.pow(inR[i], INV_GAMMA);
            outG[i] = Math.pow(inG[i], INV_GAMMA);
            outB[i] = Math.pow(inB[i], INV_GAMMA);
        }

        return new double[][]{outR, outG, outB};
    }
}
