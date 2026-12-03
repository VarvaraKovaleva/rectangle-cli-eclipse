package ru.oivt.rectanglecli.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты полиморфизма: один интерфейс Shape — разные реализации.
 * Демонстрирует, что код, работающий с Shape, не зависит 
 * от конкретного типа фигуры.
 */
class ShapePolymorphismTest {

    @Test
    @DisplayName("Shape может хранить Rectangle")
    void testShapeHoldsRectangle() {
        Shape s = new Rectangle(10, 5);
        assertEquals("Прямоугольник", s.getName());
        assertEquals(30.0, s.perimeter(), 0.001);
        assertEquals(50.0, s.area(), 0.001);
    }

    @Test
    @DisplayName("Shape может хранить Circle")
    void testShapeHoldsCircle() {
        Shape s = new Circle(5);
        assertEquals("Круг", s.getName());
        assertEquals(2 * Math.PI * 5, s.perimeter(), 0.001);
        assertEquals(Math.PI * 25, s.area(), 0.001);
    }

    @Test
    @DisplayName("Shape может хранить Triangle")
    void testShapeHoldsTriangle() {
        Shape s = new Triangle(3);
        assertEquals("Треугольник (равносторонний)", s.getName());
        assertEquals(9.0, s.perimeter(), 0.001);
    }

    @Test
    @DisplayName("Полиморфный вызов perimeter() работает для всех фигур")
    void testPolymorphicPerimeter() {
        Shape[] shapes = {
                new Rectangle(10, 5),
                new Circle(5),
                new Triangle(3)
        };
        double[] expectedPerimeters = {
                30.0,
                2 * Math.PI * 5,
                9.0
        };

        for (int i = 0; i < shapes.length; i++) {
            assertEquals(expectedPerimeters[i], shapes[i].perimeter(), 0.001,
                    "Неверный периметр для " + shapes[i].getName());
        }
    }

    @Test
    @DisplayName("Полиморфный вызов area() работает для всех фигур")
    void testPolymorphicArea() {
        Shape[] shapes = {
                new Rectangle(10, 5),
                new Circle(5),
                new Triangle(3)
        };
        double[] expectedAreas = {
                50.0,
                Math.PI * 25,
                (Math.sqrt(3) / 4) * 9
        };

        for (int i = 0; i < shapes.length; i++) {
            assertEquals(expectedAreas[i], shapes[i].area(), 0.001,
                    "Неверная площадь для " + shapes[i].getName());
        }
    }
}