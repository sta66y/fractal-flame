package model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import render.RenderEngine;
import java.util.Random;

public class AffineParams {
    private static final Logger logger = LogManager.getLogger(AffineParams.class);

    private double a;
    private double b;
    private double c;
    private double d;
    private double e;
    private double f;

    public AffineParams(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    public AffineParams(Random random){
        generateAffineParams(random);
    }

    private void generateAffineParams(Random random) {
        do {
            a = random.nextDouble(-0.8, 0.8);
            b = random.nextDouble(-0.8, 0.8);
            c = random.nextDouble(-0.8, 0.8);
            d = random.nextDouble(-0.8, 0.8);

            double det = Math.abs(a*d - b*c);
            if (det > 0 && det < 0.5) break;
        } while (true);

        e = random.nextDouble(-1.0, 1.0);
        f = random.nextDouble(-1.0, 1.0);
    }

    public double getF() {
        return f;
    }

    public void setF(double f) {
        this.f = f;
    }

    public double getE() {
        return e;
    }

    public void setE(double e) {
        this.e = e;
    }

    public double getD() {
        return d;
    }

    public void setD(double d) {
        this.d = d;
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }


    @Override
    public String toString() {
        return
            "a=" + a +
            ", b=" + b +
            ", c=" + c +
            ", d=" + d +
            ", e=" + e +
            ", f=" + f +
            '}';
    }
}
