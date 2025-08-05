public class PasswordGenarator {
    //25. **Password (3 chars)** – Generate three random lower-case letters and print them concatenated.
    public static void main(String[] args) {
        char c1 = (char)((int)(Math.random() * 26) + 'a');
        char c2 = (char)((int)(Math.random() * 26) + 'a');
        char c3 = (char)((int)(Math.random() * 26) + 'a');
        System.out.println("" + c1 + c2 + c3);
    }
}
