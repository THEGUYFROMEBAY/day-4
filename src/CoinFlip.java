public class CoinFlip {
    //22. **Coin Flip** – Randomly print `"Heads"` or `"Tails"`.
    public static void main(String[] args) {
        boolean flip = Math.random() < 0.5;
        if (flip) {
            System.out.println("Heads");
        } else {
            System.out.println("Tails");
        }
    }
}
