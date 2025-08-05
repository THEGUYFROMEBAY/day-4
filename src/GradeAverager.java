public class GradeAverager {
    //43. Grade Averager – average 3 marks and show letter grade.
    public static void main(String[] args) {
        int m1 = 85, m2 = 92, m3 = 77;
        double avg = (m1 + m2 + m3) / 3.0;
        if (avg >= 90) {
            System.out.println("A");
        } else if (avg >= 80) {
            System.out.println("B");
        } else if (avg >= 70) {
            System.out.println("C");
        } else if (avg >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }
    }
}
