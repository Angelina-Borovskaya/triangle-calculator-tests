package org.example;

public class TriangleCalculator {

    public TriangleResult calculate(double a, double b, double c) {

        // Проверка корректности длин сторон
        if (!Double.isFinite(a) || !Double.isFinite(b)
                || !Double.isFinite(c)
                || a <= 0 || b <= 0 || c <= 0) {
            return new TriangleResult(TriangleType.INVALID, 0);
        }

        // Проверка существования треугольника
        if (a + b <= c || a + c <= b || b + c <= a) {
            return new TriangleResult(TriangleType.INVALID, 0);
        }

        //тип треугольника
        TriangleType type;

        if (a == b && b == c) {
            type = TriangleType.EQUILATERAL;
        } else if (a == b || a == c || b == c) {
            type = TriangleType.ISOSCELES;
        } else {
            type = TriangleType.SCALENE;
        }

        //площадь по формуле Герона
        double p = (a + b + c) / 2;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        return new TriangleResult(type, area);
    }
}
