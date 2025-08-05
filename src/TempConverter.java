public class TempConverter {
//    2. **Temperature Converter** – Given a Fahrenheit value in a variable, convert to Celsius and print both.
    public static void main(String[] args) {
        double fahrenheit = 98.6; // You can change this value
        double celsius = (fahrenheit - 32) * 5 / 9;

        System.out.println("Fahrenheit: " + fahrenheit);
        System.out.println("Celsius: " + celsius);
    }
}
