public class MiniQuiz {
    //48. Mini-Quiz – score 3 hard-coded questions.
    public static void main(String[] args) {
        String q1Ans = "java", q2Ans = "1995", q3Ans = "green";
        String a1 = "Java", a2 = "1995", a3 = "Blue";
        int score = 0;
        if (a1.equalsIgnoreCase(q1Ans)) score++;
        if (a2.equalsIgnoreCase(q2Ans)) score++;
        if (a3.equalsIgnoreCase(q3Ans)) score++;
        System.out.println("You scored " + score + "/3");
    }
}
