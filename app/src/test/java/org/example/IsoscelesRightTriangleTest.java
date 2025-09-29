package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IsoscelesRightTriangleTest {
    private static final double EPS = 1e-9;

    @Test
    void inheritsRightTriangleBehavior() {
        IsoscelesRightTriangle t = new IsoscelesRightTriangle(5);
        assertEquals(12.5, t.getArea(), EPS);
        assertEquals(10 + 5 * Math.sqrt(2), t.getPerimeter(), EPS);
        assertEquals(3, t.numberOfSides());
    }
}
