public class Palindrome3 {
    //39. Palindrome-3 – check if 3-digit number is a palindrome.
    public static void main(String[] args) {
        int num = 787;
        int hundreds = num / 100;
        int ones = num % 10;
        if (hundreds == ones) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }
}
