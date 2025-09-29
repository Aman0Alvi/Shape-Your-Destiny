package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircleTest {
    private static final double EPS = 1e-9;

    @Test
    void areaAndPerimeter() {
        Circle c = new Circle(3.0);
        assertEquals(Math.PI * 9.0, c.getArea(), EPS);
        assertEquals(2 * Math.PI * 3.0, c.getPerimeter(), EPS);
    }

    @Test
    void rejectsNonPositive() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(0));
        assertThrows(IllegalArgumentException.class, () -> new Circle(-2));
    }
}
