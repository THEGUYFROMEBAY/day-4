public class RomanNumerals {
    //18. **Roman Numerals I-V** – Map numbers 1-5 to their Roman numeral string.
    public static void main(String[] args) {
        int number = 3;
        switch (number) {
            case 1:
                System.out.println("I");
                break;
            case 2:
                System.out.println("II");
                break;
            case 3:
                System.out.println("III");
                break;
            case 4:
                System.out.println("IV");
                break;
            case 5:
                System.out.println("V");
                break;
            default:
                System.out.println("Invalid");
        }
    }
}
