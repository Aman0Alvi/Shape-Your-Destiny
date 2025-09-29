package org.example;

public class Square extends Rectangle {
    public Square(double side) {
        super(side, side);
    }

    public double getSide() { return l; } // l == w from Rectangle
}
