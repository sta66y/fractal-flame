package image;

import model.Histogram;

public class ImageProcessor {
    private final Normalizer normalizer;
    private final LogCorrection logCorrection;
    private final GammaCorrection gammaCorrection;

    public ImageProcessor(Normalizer normalizer, LogCorrection logCorrection, GammaCorrection gammaCorrection) {
        this.normalizer = normalizer;
        this.logCorrection = logCorrection;
        this.gammaCorrection = gammaCorrection;
    }

    public ImageProcessor() {
        this.normalizer = new Normalizer();
        this.logCorrection = new LogCorrection();
        this.gammaCorrection = new GammaCorrection();
    }

    public double[][] correctImage(Histogram histogram) {
        double[][] normalized = normalizer.normalize(histogram);
        double[][] logCorrected = logCorrection.apply(histogram, normalized);
        double[][] gammaCorrected = gammaCorrection.apply(histogram, logCorrected);

        return gammaCorrected;
    }
}
