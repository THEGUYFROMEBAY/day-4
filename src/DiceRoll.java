public class DiceRoll {
    //21. **Dice Roll** – Generate a random 1-6 and print it.
    public static void main(String[] args) {
        int roll = (int)(Math.random() * 6) + 1;
        System.out.println(roll);
    }
}
