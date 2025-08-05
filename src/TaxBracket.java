public class TaxBracket {
//15. **Tax Bracket (Simple)** – Given `double income`, print one of four bracket labels.
    public static void main(String[] args) {
        double income = 45000;
        if (income < 10000) {
            System.out.println("Low");
        } else if (income < 30000) {
            System.out.println("Middle");
        } else if (income < 100000) {
            System.out.println("High");
        } else {
            System.out.println("Very High");
        }
    }
}
