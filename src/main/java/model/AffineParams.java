package model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.Objects;
import java.util.Random;

public class AffineParams {
    private static final Logger logger = LogManager.getLogger(AffineParams.class);

    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;

    @JsonCreator
    public AffineParams(
        @JsonProperty("a") double a,
        @JsonProperty("b") double b,
        @JsonProperty("c") double c,
        @JsonProperty("d") double d,
        @JsonProperty("e") double e,
        @JsonProperty("f") double f
    ) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    public static AffineParams create(double a, double b, double c, double d, double e, double f) {
        return new AffineParams(a, b, c, d, e, f);
    }

    public static AffineParams create() {
        double[] params = generateAffineParams(new Random());
        return new AffineParams(
            params[0], params[1], params[2], params[3], params[4], params[5]
        );
    }

    public static AffineParams create(Random random) {
        double[] params = generateAffineParams(random);
        return new AffineParams(
            params[0], params[1], params[2], params[3], params[4], params[5]
        );
    }

    private static double[] generateAffineParams(Random random) {
        double[] params = new double[6];
        do {
            params[0] = random.nextDouble(-0.8, 0.8);
            params[1] = random.nextDouble(-0.8, 0.8);
            params[2] = random.nextDouble(-0.8, 0.8);
            params[3] = random.nextDouble(-0.8, 0.8);

            double det = Math.abs(params[0]*params[3] - params[1]*params[2]);
            if (det > 0 && det < 0.05) break;
        } while (true);

        params[4] = random.nextDouble(-1.0, 1.0);
        params[5] = random.nextDouble(-1.0, 1.0);

        return params;
    }

    public double getF() {
        return f;
    }

    public double getE() {
        return e;
    }

    public double getD() {
        return d;
    }

    public double getC() {
        return c;
    }

    public double getB() {
        return b;
    }

    public double getA() {
        return a;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AffineParams params = (AffineParams) o;
        return Double.compare(a, params.a) == 0 && Double.compare(b, params.b) == 0 && Double.compare(c, params.c) == 0 && Double.compare(d, params.d) == 0 && Double.compare(e, params.e) == 0 && Double.compare(f, params.f) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c, d, e, f);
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
