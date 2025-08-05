public class VowelConstanent {
    //19. **Vowel or Consonant (Switch)** – Use `switch` on a lower-case `char` to decide.
    public static void main(String[] args) {
        char letter = 'e';
        switch (letter) {
            case 'a', 'e', 'i', 'o', 'u':
                System.out.println("Vowel");
                break;
            default:
                System.out.println("Consonant");
        }
    }
}
