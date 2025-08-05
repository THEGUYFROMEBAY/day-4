public class CurrencyConverter {
    //42. Currency Converter – convert AMD to USD.
    public static void main(String[] args) {
        double rate = 0.0024;
        double amd = 200000;
        double usd = amd * rate;
        System.out.println((int)amd + " AMD = " + (int)usd + " USD");
    }
}
