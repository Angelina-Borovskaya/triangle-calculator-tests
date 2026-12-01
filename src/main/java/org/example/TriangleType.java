package org.example;

public enum TriangleType {

    EQUILATERAL("Равносторонний"),
    ISOSCELES("Равнобедренный"),
    SCALENE("Разносторонний"),
    INVALID("Не существует");

    private final String name;

    TriangleType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
