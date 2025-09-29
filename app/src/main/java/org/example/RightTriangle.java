package org.example;

public class RightTriangle extends Shape implements Polygon {
    protected final double l; // leg
    protected final double w; // other leg

    public RightTriangle(double legL, double legW) {
        this.l = requirePositive(legL, "leg l");
        this.w = requirePositive(legW, "leg w");
    }

    @Override
    public double getArea() {
        return 0.5 * l * w;
    }

    @Override
    public double getPerimeter() {
        // hypotenuse = sqrt(l^2 + w^2)
        return l + w + Math.hypot(l, w);
    }

    @Override
    public int numberOfSides() {
        return 3;
    }

    public double getLegL() { return l; }
    public double getLegW() { return w; }
}
