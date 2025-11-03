public class TriangleIntegration {

    public static String identifyTriangle(int a, int b, int c) {
        // Check for invalid or impossible triangle first
        if (a <= 0 || b <= 0 || c <= 0)
            return "Invalid Input: sides must be greater than zero";
        if (a + b <= c || a + c <= b || b + c <= a)
            return "Its not a triangle";

        // --- Integration of all four modules ---
        // Check Equilateral
        String eqResult = EquilateralTriangle.equilateraltriangle(a, b, c);
        if (eqResult.equals("It is an Equilateral Triangle"))
            return eqResult;

        // Check Right-Angled
        if (RightAngleTriangle.isRightAngled(a, b, c))
            return "It is a Right-Angled Triangle";

        // Check Isosceles
        String isoResult = TriangleType.checkTriangle(a, b, c);
        if (isoResult.equals("The triangle is ISOSCELES."))
            return isoResult;

        // Check Scalene
        String scaResult = ScaleneTriangleCheck.checkScalene(a, b, c);
        if (scaResult.equals("It is a Scalene Triangle."))
            return scaResult;

        // Default fallback
        return "Unknown triangle type.";
    }

    public static void main(String[] args) {
        System.out.println(identifyTriangle(5, 5, 5)); // Equilateral
        System.out.println(identifyTriangle(3, 4, 5)); // Right-angled
        System.out.println(identifyTriangle(5, 5, 3)); // Isosceles
        System.out.println(identifyTriangle(7, 8, 9)); // Scalene
        System.out.println(identifyTriangle(1, 2, 3)); // Invalid
    }
}
