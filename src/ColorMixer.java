public class ColorMixer {
    //35. Color Mixer – mix two primary colors.
    public static void main(String[] args) {
        String c1 = "red", c2 = "blue";
        if (c1.equals(c2)) {
            System.out.println("Same color!");
        } else if ((c1.equals("red") && c2.equals("blue")) || (c1.equals("blue") && c2.equals("red"))) {
            System.out.println("purple");
        } else if ((c1.equals("red") && c2.equals("yellow")) || (c1.equals("yellow") && c2.equals("red"))) {
            System.out.println("orange");
        } else if ((c1.equals("blue") && c2.equals("yellow")) || (c1.equals("yellow") && c2.equals("blue"))) {
            System.out.println("green");
        } else {
            System.out.println("Unknown mix");
        }
    }
}
