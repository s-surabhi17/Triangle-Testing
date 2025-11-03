import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ScaleneTriangleCheckTest {

    @Test
    void testValidScaleneTriangle() {
        String result = ScaleneTriangleCheck.checkScalene(3, 4, 5);
        assertEquals("It is a Scalene Triangle.", result);
    }

    @Test
    void testNotScaleneTriangle_EqualSides() {
        String result = ScaleneTriangleCheck.checkScalene(5, 5, 4);
        assertEquals("It is NOT a Scalene Triangle.", result);
    }

    @Test
    void testNotScaleneTriangle_AllEqual() {
        String result = ScaleneTriangleCheck.checkScalene(6, 6, 6);
        assertEquals("It is NOT a Scalene Triangle.", result);
    }

    @Test
    void testInvalidTriangle() {
        String result = ScaleneTriangleCheck.checkScalene(1, 2, 3);
        assertEquals("Not a valid triangle.", result);
    }

    @Test
    void testZeroSide() {
        String result = ScaleneTriangleCheck.checkScalene(0, 4, 5);
        assertEquals("Invalid input: sides must be positive.", result);
    }

    @Test
    void testNegativeSide() {
        String result = ScaleneTriangleCheck.checkScalene(-3, 4, 5);
        assertEquals("Invalid input: sides must be positive.", result);
    }
}
