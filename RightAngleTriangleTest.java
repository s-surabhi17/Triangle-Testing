import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RightAngleTriangleTest {

    @Test
    public void testValidTriangle1() {
        assertTrue(RightAngleTriangle.isRightAngled(3, 4, 5));
    }

    @Test
    public void testValidTriangle2() {
        assertTrue(RightAngleTriangle.isRightAngled(5, 12, 13));
    }

    @Test
    public void testValidTriangle3() {
        // This should be false because 0 is not a valid triangle side
        assertFalse(RightAngleTriangle.isRightAngled(0, 12, 13));
    }

    @Test
    public void testInvalidTriangle() {
        assertFalse(RightAngleTriangle.isRightAngled(1, 2, 3));
    }
}
