public class TwoTruthsAndALie {
//    . **Two Truths & a Lie** – Store three boolean variables; print them in one line separated by spaces.
    public static void main(String[] args) {
        boolean truth1 = true;
        boolean truth2 = true;
        boolean lie = false;

        int choice = 1;

        switch (choice) {
            case 1:
                System.out.println(truth1 + " " + truth2 + " " + lie);
                break;
            default:
                System.out.println("No option selected.");
        }
    }
}
