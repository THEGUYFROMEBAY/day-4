public class LeapYearLite {

//9. **Leap Year Lite** – Given an `int year`, print `"leap"` if divisible by 4, else `"common"`. (Ignore full leap-year rules for now.)
    public static void main(String[] args) {
        int year = 2024;
        if (year % 4 == 0) {
            System.out.println("leap");
        } else {
            System.out.println("common");
        }
    }
}
