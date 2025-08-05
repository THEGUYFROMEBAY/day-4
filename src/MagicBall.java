public class MagicBall {
    //23. **Magic 8-Ball** – Print one of six random answers like "Yes", "No", "Ask again".
    public static void main(String[] args) {
        int choice = (int)(Math.random() * 6);
        if (choice == 0) {
            System.out.println("Yes");
        } else if (choice == 1) {
            System.out.println("No");
        } else if (choice == 2) {
            System.out.println("Maybe");
        } else if (choice == 3) {
            System.out.println("Ask again");
        } else if (choice == 4) {
            System.out.println("Definitely");
        } else {
            System.out.println("Unlikely");
        }
    }
}
