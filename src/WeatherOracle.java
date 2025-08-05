public class WeatherOracle {
    //29. Weather Oracle – generate a temperature and label the day.
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        int temp = rand.nextInt(51) - 10;
        if (temp < 0) {
            System.out.println(temp + " °C – Freezing");
        } else if (temp < 10) {
            System.out.println(temp + " °C – Cold");
        } else if (temp < 25) {
            System.out.println(temp + " °C – Warm");
        } else {
            System.out.println(temp + " °C – Hot");
        }
    }
}
