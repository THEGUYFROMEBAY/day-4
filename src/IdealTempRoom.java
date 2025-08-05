public class IdealTempRoom {
    //49. Ideal Room Temp – decide if AC turns on.
    public static void main(String[] args) {
        double tempC = 23.5;
        boolean isSummer = true;
        boolean acOn;
        if (isSummer) {
            acOn = tempC < 22 || tempC > 28;
        } else {
            acOn = tempC < 20 || tempC > 24;
        }
        if (acOn) {
            System.out.println("AC ON");
        } else {
            System.out.println("AC OFF");
        }
    }
}
