package model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Параметры аффинного преобразования. Хранит матрицу 2x2 (a,b,c,d) и вектор сдвига (e,f). */
public class AffineParams {
    private static final Logger logger = LogManager.getLogger(AffineParams.class);

    private static final double LINEAR_RANGE = 0.8;
    private static final double TRANSLATION_RANGE = 1.0;
    private static final double MAX_DETERMINANT = 0.5;
    private static final int MAX_ATTEMPTS = 10_000;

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
            @JsonProperty("f") double f) {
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
        return new AffineParams(params[0], params[1], params[2], params[3], params[4], params[5]);
    }

    public static AffineParams create(Random random) {
        double[] params = generateAffineParams(random);
        return new AffineParams(params[0], params[1], params[2], params[3], params[4], params[5]);
    }

    private static double[] generateAffineParams(Random random) {
        logger.info("Генерация рандомных аффинных параметров...");

        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {
            double a = random.nextDouble(-LINEAR_RANGE, LINEAR_RANGE);
            double b = random.nextDouble(-LINEAR_RANGE, LINEAR_RANGE);
            double c = random.nextDouble(-LINEAR_RANGE, LINEAR_RANGE);
            double d = random.nextDouble(-LINEAR_RANGE, LINEAR_RANGE);

            double det = Math.abs(a * d - b * c);
            if (det > 0 && det < MAX_DETERMINANT) {
                double e = random.nextDouble(-TRANSLATION_RANGE, TRANSLATION_RANGE);
                double f = random.nextDouble(-TRANSLATION_RANGE, TRANSLATION_RANGE);
                return new double[] {a, b, c, d, e, f};
            }
        }

        throw new IllegalStateException("Не удалось сгенерировать AffineParams");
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
        return Double.compare(a, params.a) == 0
                && Double.compare(b, params.b) == 0
                && Double.compare(c, params.c) == 0
                && Double.compare(d, params.d) == 0
                && Double.compare(e, params.e) == 0
                && Double.compare(f, params.f) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c, d, e, f);
    }

    @Override
    public String toString() {
        return "{a=" + a + ", b=" + b + ", c=" + c + ", d=" + d + ", e=" + e + ", f=" + f + '}';
    }
}
