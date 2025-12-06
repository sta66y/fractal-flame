package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class AffineParamsTest {

    @Test
    @DisplayName("Должен создавать объект с заданными параметрами")
    void create_ShouldReturnCorrectObject_WhenParametersGiven() {
        AffineParams params = AffineParams.create(1.0, 2.0, 3.0, 4.0, 5.0, 6.0);

        assertEquals(1.0, params.getA());
        assertEquals(2.0, params.getB());
        assertEquals(3.0, params.getC());
        assertEquals(4.0, params.getD());
        assertEquals(5.0, params.getE());
        assertEquals(6.0, params.getF());
    }

    @Test
    @DisplayName("Должен создавать объект с рандомными параметрами (без Random)")
    void create_ShouldReturnRandomObject_WhenNoArguments() {
        AffineParams params1 = AffineParams.create();
        AffineParams params2 = AffineParams.create();

        assertNotNull(params1);
        assertNotNull(params2);
        assertTrue(params1.getE() >= -1.0 && params1.getE() <= 1.0);
        assertTrue(params1.getF() >= -1.0 && params1.getF() <= 1.0);
    }

    @Test
    @DisplayName("Должен создавать объект с заданным Random")
    void create_ShouldReturnRandomObject_WhenRandomProvided() {
        Random random = new Random(12345);
        AffineParams params1 = AffineParams.create(random);
        AffineParams params2 = AffineParams.create(random);

        assertNotNull(params1);
        assertNotNull(params2);

        assertTrue(params1.getE() >= -1.0 && params1.getE() <= 1.0);
        assertTrue(params1.getF() >= -1.0 && params1.getF() <= 1.0);
    }
}
