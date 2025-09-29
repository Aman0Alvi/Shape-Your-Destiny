package org.example;

public abstract class Shape {
    public abstract double getArea();
    public abstract double getPerimeter();

    protected static double requirePositive(double x, String name) {    // for validating positive dimensions
        if (x <= 0) throw new IllegalArgumentException(name + " must be > 0");
        return x;
    }
}
