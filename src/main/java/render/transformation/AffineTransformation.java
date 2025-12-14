package render.transformation;

import model.AffineParams;

/** Аффинное преобразование: применяет матрицу 2x2 и сдвиг к точке. */
public class AffineTransformation {
    private final AffineParams affineParams;

    public AffineTransformation(AffineParams affineParams) {
        this.affineParams = affineParams;
    }

    public double[] apply(double x, double y) {
        return new double[] {
            affineParams.getA() * x + affineParams.getB() * y + affineParams.getC(),
            affineParams.getD() * x + affineParams.getE() * y + affineParams.getF()
        };
    }
}
