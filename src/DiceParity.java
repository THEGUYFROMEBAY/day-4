public class DiceParity {
    //30. Dice Parity – roll one die, show the number and even/odd.
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        int d = rand.nextInt(6) + 1;
        if (d % 2 == 0) {
            System.out.println("Roll: " + d + " (even)");
        } else {
            System.out.println("Roll: " + d + " (odd)");
        }
    }
}
