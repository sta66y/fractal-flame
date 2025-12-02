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
        a = random.nextDouble(-0.5, 0.5);
        e = random.nextDouble(-0.5, 0.5);
        b = random.nextDouble(-0.3, 0.3);
        d = random.nextDouble(-0.3, 0.3);
        c = random.nextDouble(-0.5, 0.5);
        f = random.nextDouble(-0.5, 0.5);

        logger.debug("Сгенерированые аффинные параметры: a = {}, b = {}, c = {}, d = {}, e = {}, f = {}",
            a, b, c, d, e, f);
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
