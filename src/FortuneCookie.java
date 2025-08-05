public class FortuneCookie {
    //46. Fortune Cookie – print random fortune plus lucky number.
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        String[] fortunes = {
                "Success is near.",
                "A journey awaits.",
                "Today is your day.",
                "Luck follows you.",
                "Patience pays off.",
                "Adventure incoming."
        };
        int idx = rand.nextInt(6);
        int lucky = rand.nextInt(99) + 1;
        System.out.println(fortunes[idx] + " Lucky # " + lucky);
    }
}
