package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SquareTest {
    private static final double EPS = 1e-9;

    @Test
    void inheritsRectangleBehavior() {
        Square s = new Square(2.5);
        assertEquals(6.25, s.getArea(), EPS);
        assertEquals(10.0, s.getPerimeter(), EPS);
        assertEquals(4, s.numberOfSides());
    }
}
