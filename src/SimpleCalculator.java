public class SimpleCalculator {
    //20. **Simple Calculator** – Two `double` values and a `char op` (`+`, `-`, `*`, `/`) → print the result.
    public static void main(String[] args) {
        double a = 10;
        double b = 5;
        char op = '+';
        switch (op) {
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                System.out.println(a / b);
                break;
            default:
                System.out.println("Invalid operator");
        }
    }
}
