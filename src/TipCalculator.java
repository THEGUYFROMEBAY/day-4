public class TipCalculator {
    //41. Tip Calculator – show bill, tip, total.
    public static void main(String[] args) {
        double bill = 8300;
        int percent = 10;
        double tip = bill * percent / 100;
        double total = bill + tip;
        System.out.println("Bill " + (int)bill + " AMD, Tip " + (int)tip + ", Total " + (int)total);
    }
}
