package org.example;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TriangleCalculator calculator = new TriangleCalculator();

        System.out.println("Калькулятор треугольников");

        System.out.print("Введите сторону a: ");
        double a = scanner.nextDouble();

        System.out.print("Введите сторону b: ");
        double b = scanner.nextDouble();

        System.out.print("Введите сторону c: ");
        double c = scanner.nextDouble();

        TriangleResult result = calculator.calculate(a, b, c);

        System.out.println("Тип: " + result.getType().getName());
        System.out.printf("Площадь: %.2f%n", result.getArea());

        scanner.close();
    }
}
