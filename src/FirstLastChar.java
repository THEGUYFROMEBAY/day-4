public class FirstLastChar {
    //36. First & Last Char – print first and last characters of a 3-letter word.
    public static void main(String[] args) {
        String word = "cat";
        char first = word.charAt(0);
        char last = word.charAt(2);
        System.out.println(first + " " + last);
    }
}
