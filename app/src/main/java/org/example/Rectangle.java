package org.example;

public class Rectangle extends Shape implements Polygon {
    protected final double l;
    protected final double w;

    public Rectangle(double length, double width) {
        this.l = requirePositive(length, "length");
        this.w = requirePositive(width, "width");
    }

    @Override
    public double getArea() {
        return l * w;
    }

    @Override
    public double getPerimeter() {
        return 2 * (l + w);
    }

    @Override
    public int numberOfSides() {
        return 4;
    }

    public double getLength() { return l; }
    public double getWidth() { return w; }
}
