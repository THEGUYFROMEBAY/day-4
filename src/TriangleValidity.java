public class TriangleValidity {
    //31. Triangle Validity – decide if three lengths form a triangle.
    public static void main(String[] args) {
        double a = 3, b = 4, c = 5;
        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Valid");
        } else {
            System.out.println("Not valid");
        }
    }
}
