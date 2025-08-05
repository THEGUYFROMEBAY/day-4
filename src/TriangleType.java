public class TriangleType {
    //14. **Triangle Type** – With three side lengths, print `"Equilateral"`, `"Isosceles"`, or `"Scalene"` (assume valid triangle).
    public static void main(String[] args) {
        int a = 5, b = 5, c = 5;
        if (a == b && b == c) {
            System.out.println("Equilateral");
        } else if (a == b || b == c || a == c) {
            System.out.println("Isosceles");
        } else {
            System.out.println("Scalene");
        }
    }
}
