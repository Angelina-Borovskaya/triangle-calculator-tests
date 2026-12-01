package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

public class TriangleCalculatorTest {

    private final TriangleCalculator calculator =
            new TriangleCalculator();

    @Test
    @DisplayName("ST-01: Нулевая сторона")
    void st01_invalidSide() {
        // Arrange
        double a = 0, b = 4, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("ST-02: Нарушение неравенства треугольника")
    void st02_triangleInequality() {
        // Arrange
        double a = 1, b = 2, c = 3;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("ST-03: Равносторонний треугольник")
    void st03_equilateralTriangle() {
        // Arrange
        double a = 5, b = 5, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.EQUILATERAL);
        assertThat(result.getArea())
                .isCloseTo(10.83, within(0.01));
    }

    @Test
    @DisplayName("ST-04: Равнобедренный треугольник")
    void st04_isoscelesTriangle() {
        // Arrange
        double a = 5, b = 5, c = 6;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.ISOSCELES);
        assertThat(result.getArea())
                .isCloseTo(12.00, within(0.01));
    }

    @Test
    @DisplayName("ST-05: Разносторонний треугольник")
    void st05_scaleneTriangle() {
        // Arrange
        double a = 3, b = 4, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.SCALENE);
        assertThat(result.getArea())
                .isCloseTo(6.00, within(0.01));
    }


    @Test
    @DisplayName("CT-01: Сторона a имеет значение NaN")
    void ct01_nanSideA() {
        // Arrange
        double a = Double.NaN, b = 4, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-02: Сторона b имеет значение Infinity")
    void ct02_infiniteSideB() {
        // Arrange
        double a = 4, b = Double.POSITIVE_INFINITY, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-03: Сторона c имеет значение NaN")
    void ct03_nanSideC() {
        // Arrange
        double a = 4, b = 5, c = Double.NaN;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-05: Нулевая сторона b")
    void ct05_zeroSideB() {
        // Arrange
        double a = 4, b = 0, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-06: Нулевая сторона c")
    void ct06_zeroSideC() {
        // Arrange
        double a = 4, b = 5, c = 0;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-08: Нарушение неравенства a + c > b")
    void ct08_triangleInequalityB() {
        // Arrange
        double a = 2, b = 5, c = 2;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-09: Нарушение неравенства b + c > a")
    void ct09_triangleInequalityA() {
        // Arrange
        double a = 5, b = 2, c = 2;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.INVALID);
        assertThat(result.getArea())
                .isCloseTo(0.00, within(0.01));
    }

    @Test
    @DisplayName("CT-12: Равнобедренный треугольник a == c")
    void ct12_isoscelesAC() {
        // Arrange
        double a = 5, b = 6, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.ISOSCELES);
        assertThat(result.getArea())
                .isCloseTo(12.00, within(0.01));
    }

    @Test
    @DisplayName("CT-13: Равнобедренный треугольник b == c")
    void ct13_isoscelesBC() {
        // Arrange
        double a = 6, b = 5, c = 5;

        // Act
        TriangleResult result = calculator.calculate(a, b, c);

        // Assert
        assertThat(result.getType())
                .isEqualTo(TriangleType.ISOSCELES);
        assertThat(result.getArea())
                .isCloseTo(12.00, within(0.01));
    }
}
