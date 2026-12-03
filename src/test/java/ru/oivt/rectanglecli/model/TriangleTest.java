package ru.oivt.rectanglecli.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-тесты для класса Triangle (равносторонний).
 */
class TriangleTest {

    @Test
    @DisplayName("Периметр равностороннего треугольника a=3 равен 9")
    void testPerimeter() {
        Triangle t = new Triangle(3);
        assertEquals(9.0, t.perimeter(), 0.0001);
    }

    @Test
    @DisplayName("Площадь равностороннего a=3 ≈ 3.897 ((√3/4)·a²)")
    void testArea() {
        Triangle t = new Triangle(3);
        double expected = (Math.sqrt(3) / 4) * 9;
        assertEquals(expected, t.area(), 0.0001);
    }

    @Test
    @DisplayName("getName() возвращает 'Треугольник (равносторонний)'")
    void testGetName() {
        assertEquals("Треугольник (равносторонний)", new Triangle(3).getName());
    }

    @Test
    @DisplayName("Сторона возвращается корректно")
    void testGetSide() {
        assertEquals(4.5, new Triangle(4.5).getSide(), 0.0001);
    }

    @Test
    @DisplayName("Площадь треугольника a=1 равна √3/4")
    void testAreaUnitTriangle() {
        assertEquals(Math.sqrt(3) / 4, new Triangle(1).area(), 0.0001);
    }
}