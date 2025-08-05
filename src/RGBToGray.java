public class RGBToGray {
    //47. RGB to Gray – convert color to grayscale average.
    public static void main(String[] args) {
        int r = 120, g = 200, b = 90;
        int gray = (r + g + b) / 3;
        System.out.println("gray(" + gray + ")");
    }
}
