package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {
    private static final double EPS = 1e-9;

    @Test
    void areaPerimeterSides() {
        Rectangle r = new Rectangle(4, 5);
        assertEquals(20, r.getArea(), EPS);
        assertEquals(18, r.getPerimeter(), EPS);
        assertEquals(4, r.numberOfSides());
    }
}
