public class QuadrantLocator {
    //32. Quadrant Locator – say where point (x,y) lies.
    public static void main(String[] args) {
        double x = -3.2, y = 0;
        if (x == 0 && y == 0) {
            System.out.println("Origin");
        } else if (x == 0) {
            System.out.println("Y-Axis");
        } else if (y == 0) {
            System.out.println("X-Axis");
        } else if (x > 0 && y > 0) {
            System.out.println("Quadrant I");
        } else if (x < 0 && y > 0) {
            System.out.println("Quadrant II");
        } else if (x < 0 && y < 0) {
            System.out.println("Quadrant III");
        } else {
            System.out.println("Quadrant IV");
        }
    }
}
