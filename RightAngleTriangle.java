 import java.util.Arrays;
import java.util.Scanner;

public class RightAngleTriangle {

    public static boolean isRightAngled(double a, double b, double c) {
        // Reject invalid sides
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }

        // Sort the sides so that the largest side is considered the hypotenuse
        double[] sides = {a, b, c};
        Arrays.sort(sides);

        // Compare using Pythagoras theorem with a small tolerance
        return Math.abs(Math.pow(sides[0], 2) + Math.pow(sides[1], 2) - Math.pow(sides[2], 2)) < 1e-9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three sides: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (isRightAngled(a, b, c))
            System.out.println("Forms a right-angled triangle");
        else
            System.out.println("Does not form a right-angled triangle");
    }
}
