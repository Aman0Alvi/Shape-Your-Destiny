package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RightTriangleTest {
    private static final double EPS = 1e-9;

    @Test
    void areaPerimeterSides_ThreeFourFive() {
        RightTriangle t = new RightTriangle(3, 4);
        assertEquals(6, t.getArea(), EPS);
        assertEquals(12, t.getPerimeter(), EPS); // 3 + 4 + 5
        assertEquals(3, t.numberOfSides());
    }
}
