public class NumberGuess {
    //27. Number Guess (one shot) – compare guess with a secret number 1–10.
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        int secret = rand.nextInt(10) + 1;
        int guess = 7;
        if (guess == secret) {
            System.out.println("Hit!");
        } else {
            System.out.println("Miss, secret was " + secret);
        }
    }
}
