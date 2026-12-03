package ru.oivt.rectanglecli.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-тесты для класса Circle.
 * Проверяем формулы площади и периметра (длины окружности).
 */
class CircleTest {

    @Test
    @DisplayName("Площадь круга r=5 должна быть ≈ 78.54 (π·25)")
    void testArea() {
        Circle c = new Circle(5);
        assertEquals(Math.PI * 25, c.area(), 0.001);
    }

    @Test
    @DisplayName("Периметр (длина окружности) r=5 должен быть ≈ 31.42 (2π·5)")
    void testPerimeter() {
        Circle c = new Circle(5);
        assertEquals(2 * Math.PI * 5, c.perimeter(), 0.001);
    }

    @Test
    @DisplayName("getName() возвращает 'Круг'")
    void testGetName() {
        assertEquals("Круг", new Circle(5).getName());
    }

    @Test
    @DisplayName("Радиус возвращается корректно")
    void testGetRadius() {
        assertEquals(3.5, new Circle(3.5).getRadius(), 0.0001);
    }

    @Test
    @DisplayName("Площадь круга r=1 равна π")
    void testAreaUnitCircle() {
        assertEquals(Math.PI, new Circle(1).area(), 0.0001);
    }

    @Test
    @DisplayName("Периметр круга r=1 равен 2π")
    void testPerimeterUnitCircle() {
        assertEquals(2 * Math.PI, new Circle(1).perimeter(), 0.0001);
    }
}