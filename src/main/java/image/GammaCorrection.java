package image;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Применяет гамма-коррекцию к нормализованным каналам изображения.
 */
public class GammaCorrection {
    private static final Logger logger = LogManager.getLogger(GammaCorrection.class);

    private final double invGamma;

    public GammaCorrection(double gamma) {
        invGamma = 1.0 / gamma;
    }

    public double[][] apply(double[][] normalized) {
        logger.info("Применение гамма коррекции...");
        double[] inR = normalized[0];
        double[] inG = normalized[1];
        double[] inB = normalized[2];

        int size = inR.length;

        double[] outR = new double[size];
        double[] outG = new double[size];
        double[] outB = new double[size];

        for (int i = 0; i < size; i++) {
            outR[i] = Math.pow(inR[i], invGamma);
            outG[i] = Math.pow(inG[i], invGamma);
            outB[i] = Math.pow(inB[i], invGamma);
        }

        return new double[][] {outR, outG, outB};
    }
}
