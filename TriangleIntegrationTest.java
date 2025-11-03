import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TriangleIntegrationTest {

    @Test
    void testEquilateral() {
        assertEquals("It is an Equilateral Triangle", TriangleIntegration.identifyTriangle(5, 5, 5));
    }

    @Test
    void testRightAngled() {
        assertEquals("It is a Right-Angled Triangle", TriangleIntegration.identifyTriangle(3, 4, 5));
    }

    @Test
    void testIsosceles() {
        assertEquals("The triangle is ISOSCELES.", TriangleIntegration.identifyTriangle(5, 5, 3));
    }

    @Test
    void testScalene() {
        assertEquals("It is a Scalene Triangle.", TriangleIntegration.identifyTriangle(7, 8, 9));
    }

    @Test
    void testInvalidTriangle() {
        assertEquals("Its not a triangle", TriangleIntegration.identifyTriangle(1, 2, 3));
    }

    @Test
    void testZeroSide() {
        assertEquals("Invalid Input: sides must be greater than zero", TriangleIntegration.identifyTriangle(0, 4, 5));
    }
}
