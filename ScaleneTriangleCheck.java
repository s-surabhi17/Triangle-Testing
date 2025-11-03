public class ScaleneTriangleCheck {

    // Function to check type of triangle
    public static String checkScalene(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Invalid input: sides must be positive.";
        } else if (a + b <= c || a + c <= b || b + c <= a) {
            return "Not a valid triangle.";
        } else {
            if (a != b && b != c && a != c)
                return "It is a Scalene Triangle.";
            else
                return "It is NOT a Scalene Triangle.";
        }
    }

    // Optional main for user input
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter side a: ");
        int a = sc.nextInt();
        System.out.print("Enter side b: ");
        int b = sc.nextInt();
        System.out.print("Enter side c: ");
        int c = sc.nextInt();
        System.out.println(checkTriangle(a, b, c));
        sc.close();
    }
}
