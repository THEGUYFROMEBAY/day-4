public class RPSLabel {
    //17. **Rock, Paper, Scissors Label** – Given an `int 0-2`, print `"Rock"`, `"Paper"`, or `"Scissors"`.
    public static void main(String[] args) {
        int choice = 1;
        switch (choice) {
            case 0:
                System.out.println("Rock");
                break;
            case 1:
                System.out.println("Paper");
                break;
            case 2:
                System.out.println("Scissors");
                break;
            default:
                System.out.println("Invalid");
        }
    }
}