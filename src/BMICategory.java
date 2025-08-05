public class BMICategory {
    //12. **BMI Category** – Given `double bmi`, print `"Underweight"`, `"Normal"`, `"Overweight"`, `"Obese"`.
    public static void main(String[] args) {
        double bmi = 27.5;
        if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi < 25) {
            System.out.println("Normal");
        } else if (bmi < 30) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obese");
        }
    }
}
