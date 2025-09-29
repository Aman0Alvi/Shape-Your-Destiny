package org.example;

import java.util.List;

public class App {
  public static void main(String[] args) {
    List<Shape> shapes = List.of(
        new Circle(3),
        new Rectangle(4, 5),
        new RightTriangle(3, 4),
        new Square(2.5),
        new IsoscelesRightTriangle(5)
    );

    for (Shape s : shapes) {
      System.out.printf("%-25s area=%8.4f perimeter=%8.4f", s.getClass().getSimpleName(), s.getArea(), s.getPerimeter());
      if (s instanceof Polygon p) {
        System.out.printf(" (sides=%d)", p.numberOfSides());
      }
      System.out.println();
    }
  }
}