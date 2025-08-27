package com.sunmisola.sut;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class GeometryUtilTest {

    @BeforeAll
    static void setupAll() {
        System.out.println(" Before All Tests: Setting up shared resources...");
    }

    @BeforeEach
    void setupEach() {
        System.out.println("  Before Each Test: Starting a new test case...");
    }

    @AfterEach
    void tearDownEach() {
        System.out.println(" After Each Test: Cleaning up after test case...");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println(" After All Tests: All tests completed. Cleaning up...");
    }

    @Test
    @DisplayName(" Test Area of Circle with Radius 5")
    void testAreaOfCircle() {
        double radius = 5.0;
        double expected = Math.PI * radius * radius;
        double actual = GeometryUtil.areaOfCircle(radius);
        assertEquals(expected, actual, 0.0001);
    }

    @Test
    @DisplayName(" Test Area of Triangle with Base 4 and Height 6")
    void testAreaOfTriangle() {
        double base = 4.0;
        double height = 6.0;
        double expected = 0.5 * base * height;
        double actual = GeometryUtil.areaOfTriangle(base, height);
        assertEquals(expected, actual, 0.0001);
    }

    @Test
    @DisplayName(" Test Area of Square with Side 3")
    void testAreaOfSquare() {
        double side = 3.0;
        double expected = side * side;
        double actual = GeometryUtil.areaOfSquare(side);
        assertEquals(expected, actual, 0.0001);
    }

    @Test
    @Disabled(" This test is disabled for demonstration purposes.")
    @DisplayName(" Disabled Test")
    void disabledTest() {
        fail("This test should be disabled.");
    }
}