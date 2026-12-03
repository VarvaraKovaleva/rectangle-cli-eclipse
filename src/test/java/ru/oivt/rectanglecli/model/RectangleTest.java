package ru.oivt.rectanglecli.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-тесты для класса Rectangle.
 * Проверяем, что формулы вычисляются корректно.
 */
class RectangleTest {

    @Test
    @DisplayName("Периметр 10x5 должен быть 30")
    void testPerimeter() {
        Rectangle r = new Rectangle(10, 5);
        // assertEquals(ожидаемое, фактическое, погрешность)
        assertEquals(30.0, r.perimeter(), 0.001);
    }

    @Test
    @DisplayName("Площадь 10x5 должна быть 50")
    void testArea() {
        Rectangle r = new Rectangle(10, 5);
        assertEquals(50.0, r.area(), 0.001);
    }

    @Test
    @DisplayName("Диагональ 3x4 должна быть 5 (пифагорова тройка)")
    void testDiagonal() {
        Rectangle r = new Rectangle(3, 4);
        // 3-4-5 — идеальный тест для диагонали
        assertEquals(5.0, r.diagonal(), 0.001);
    }

    @Test
    @DisplayName("Радиус вписанной окружности квадрата 4x4 должен быть 2")
    void testInscribedCircleRadiusForSquare() {
        Rectangle square = new Rectangle(4, 4);
        assertEquals(2.0, square.inscribedCircleRadius(), 0.001);
    }

    @Test
    @DisplayName("Для не-квадрата вписанная окружность должна бросать исключение")
    void testInscribedCircleRadiusForRectangleThrows() {
        Rectangle rect = new Rectangle(4, 5);
        // assertThrows проверяет, что вызов метода выбросит ожидаемое исключение
        assertThrows(IllegalStateException.class, rect::inscribedCircleRadius);
    }

    @Test
    @DisplayName("Квадрат определяется корректно")
    void testIsSquare() {
        assertTrue(new Rectangle(4, 4).isSquare());
        assertFalse(new Rectangle(4, 5).isSquare());
        // Проверка на погрешность double: 4.0000000001 ≈ 4
        assertTrue(new Rectangle(4.0000000001, 4).isSquare());
    }
    
    @Test
    @DisplayName("getName() возвращает 'Прямоугольник'")
    void testGetName() {
        assertEquals("Прямоугольник", new Rectangle(10, 5).getName());
    }

    @Test
    @DisplayName("Квадрат определяется с учётом погрешности double")
    void testIsSquareWithTolerance() {
        // 4.0000000001 и 4 — это "квадрат" с точки зрения double
        assertTrue(new Rectangle(4.0000000001, 4).isSquare());
        // 4.1 и 4 — уже не квадрат
        assertFalse(new Rectangle(4.1, 4).isSquare());
    }

    @Test
    @DisplayName("Очень маленькие числа")
    void testTinyValues() {
        Rectangle r = new Rectangle(0.0001, 0.0002);
        assertEquals(2 * (0.0001 + 0.0002), r.perimeter(), 1e-12);
        assertEquals(0.0001 * 0.0002, r.area(), 1e-12);
    }

    @Test
    @DisplayName("Очень большие числа")
    void testLargeValues() {
        Rectangle r = new Rectangle(1e6, 2e6);
        assertEquals(2 * (1e6 + 2e6), r.perimeter(), 1e-3);
        assertEquals(2e12, r.area(), 1e-3);
    }
}
