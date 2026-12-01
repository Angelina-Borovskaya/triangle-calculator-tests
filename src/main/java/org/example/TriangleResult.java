package org.example;

public class TriangleResult {

    private final TriangleType type;
    private final double area;

    public TriangleResult(TriangleType type, double area) {
        this.type = type;
        this.area = area;
    }

    public TriangleType getType() {
        return type;
    }

    public double getArea() {
        return area;
    }
}
