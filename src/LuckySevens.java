public class LuckySevens {
    //26. Lucky Sevens – roll two dice and cheer if their total is 7.
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        int die1 = rand.nextInt(6) + 1;
        int die2 = rand.nextInt(6) + 1;
        int total = die1 + die2;
        if (total == 7) {
            System.out.println("Die1=" + die1 + " Die2=" + die2 + " → Lucky! You rolled 7");
        } else {
            System.out.println("Die1=" + die1 + " Die2=" + die2 + " → You rolled " + total + " (" + die1 + "+" + die2 + ")");
        }
    }
}
