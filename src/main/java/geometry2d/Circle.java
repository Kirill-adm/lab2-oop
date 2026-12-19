package geometry2d;

import exceptions.IncorrectRadiusException;

public class Circle implements Figure {
    private final double radius;

    public Circle(double radius) {
        if (radius <= 0)
            throw new IncorrectRadiusException("Radius must be greater than 0");

        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return Math.PI * 2 * radius;
    }

    @Override
    public String toString() {
        return "Circle{radius=" + radius + "}";
    }
}
