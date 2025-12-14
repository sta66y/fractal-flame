package render;

import java.awt.Color;

public class SymmetryTransformer {
    private final int symmetryLevel;
    private final double[] cosAngles;
    private final double[] sinAngles;

    public SymmetryTransformer(int symmetryLevel) {
        this.symmetryLevel = symmetryLevel;

        this.cosAngles = new double[symmetryLevel];
        this.sinAngles = new double[symmetryLevel];

        double angleStep = 2 * Math.PI / symmetryLevel;
        for (int i = 0; i < symmetryLevel; i++) {
            double angle = i * angleStep;
            cosAngles[i] = Math.cos(angle);
            sinAngles[i] = Math.sin(angle);
        }
    }

    public int getSymmetryLevel() {
        return symmetryLevel;
    }

    public double[][] applySymmetry(double x, double y) {
        if (symmetryLevel == 1) {
            return new double[][] {{x, y}};
        }

        double[][] result = new double[symmetryLevel][2];

        for (int i = 0; i < symmetryLevel; i++) {
            double xRotated = x * cosAngles[i] - y * sinAngles[i];
            double yRotated = x * sinAngles[i] + y * cosAngles[i];

            result[i][0] = xRotated;
            result[i][1] = yRotated;
        }

        return result;
    }

    public Color[] applySymmetry(Color color) {
        if (symmetryLevel == 1) {
            return new Color[] {color};
        }

        Color[] result = new Color[symmetryLevel];
        for (int i = 0; i < symmetryLevel; i++) {
            result[i] = color;
        }

        return result;
    }
}
