public class CharCodes {
//    5. **Char Codes** – Store a char (e.g. 'A') and print its Unicode integer value using casting.
    public static void main(String[] args) {
        char letter = 'A';
        int choice = 1;

        switch (choice) {
            case 1:
                int unicodeValue = (int) letter;
                System.out.println("Character: " + letter);
                System.out.println("Unicode value: " + unicodeValue);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
