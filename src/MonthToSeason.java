public class MonthToSeason {
    //16. **Month to Season** – Use `switch` on month number to print the season name.
    public static void main(String[] args) {
        int month = 4;
        switch (month) {
            case 12, 1, 2:
                System.out.println("Winter");
                break;
            case 3, 4, 5:
                System.out.println("Spring");
                break;
            case 6, 7, 8:
                System.out.println("Summer");
                break;
            case 9, 10, 11:
                System.out.println("Fall");
                break;
            default:
                System.out.println("Invalid month");
        }
    }
}
