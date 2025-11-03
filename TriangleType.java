public class TriangleType {

    // Method to check triangle type (so we can test it easily)
    public static String checkTriangle(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0)
            return "Invalid input: sides must be positive numbers.";

        if (a + b <= c || a + c <= b || b + c <= a)
            return "Not a valid triangle.";

        if ((a == b && b != c) || (b == c && c != a) || (a == c && c != b))
            return "The triangle is ISOSCELES.";

        return "The triangle is NOT isosceles.";
    }

   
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
