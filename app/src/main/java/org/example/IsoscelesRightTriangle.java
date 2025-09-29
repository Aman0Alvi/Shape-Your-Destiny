package org.example;

public class IsoscelesRightTriangle extends RightTriangle {
    public IsoscelesRightTriangle(double leg) {
        super(leg, leg);
    }

    public double getLeg() { return l; } // l == w from RightTriangle
}
