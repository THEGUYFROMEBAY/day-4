public class ParkingFee {
    //44. Parking Fee – calculate fixed fee from hours.
    public static void main(String[] args) {
        int hours = 4;
        int fee;
        if (hours == 1) fee = 500;
        else if (hours == 2) fee = 900;
        else if (hours == 3) fee = 1200;
        else if (hours == 4 || hours == 5) fee = 1500;
        else fee = 0;
        System.out.println(fee + " AMD");
    }
}
