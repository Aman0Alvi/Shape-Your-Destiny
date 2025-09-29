package org.example;

public class Circle extends Shape {
    private final double r;

    public Circle(double radius) {
        this.r = requirePositive(radius, "radius");
    }

    @Override
    public double getArea() {
        return Math.PI * r * r;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * r;
    }

    public double getRadius() { return r; }
}
