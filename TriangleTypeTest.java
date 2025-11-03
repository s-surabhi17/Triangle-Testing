import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TriangleTypeTest {

    @Test
    void testIsoscelesTriangle1() {
        String result = TriangleType.checkTriangle(5, 5, 3);
        assertEquals("The triangle is ISOSCELES.", result);
    }

    @Test
    void testIsoscelesTriangle2() {
        String result = TriangleType.checkTriangle(7, 4, 7);
        assertEquals("The triangle is ISOSCELES.", result);
    }

    @Test
    void testNotIsoscelesTriangle() {
        String result = TriangleType.checkTriangle(3, 4, 5);
        assertEquals("The triangle is NOT isosceles.", result);
    }

    @Test
    void testInvalidTriangle() {
        String result = TriangleType.checkTriangle(1, 2, 3);
        assertEquals("Not a valid triangle.", result);
    }

    @Test
    void testNegativeSide() {
        String result = TriangleType.checkTriangle(-3, 4, 5);
        assertEquals("Invalid input: sides must be positive numbers.", result);
    }

    @Test
    void testZeroSide() {
        String result = TriangleType.checkTriangle(0, 4, 4);
        assertEquals("Invalid input: sides must be positive numbers.", result);
    }

    @Test
    void testEquilateralTriangle() {
        String result = TriangleType.checkTriangle(5, 5, 5);
        assertEquals("The triangle is NOT isosceles.", result);
    }
}
