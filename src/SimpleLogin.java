public class SimpleLogin {
    //45. Simple Login – basic credential check.
    public static void main(String[] args) {
        String USER = "admin", PASS = "1234";
        String u = "user", p = "1234";
        if (u.equals(USER) && p.equals(PASS)) {
            System.out.println("Welcome");
        } else {
            System.out.println("Denied");
        }
    }
}
