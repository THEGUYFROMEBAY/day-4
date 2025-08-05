public class CaseSwitcher {
    //37. Case Switcher – flip the case of one letter.
    public static void main(String[] args) {
        char ch = 'A';
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);
        } else if (ch >= 'a' && ch <= 'z') {
            ch = (char)(ch - 32);
        }
        System.out.println(ch);
    }
}
