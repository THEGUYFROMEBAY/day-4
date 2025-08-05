public class CardPicker {
    //28. Card Picker – print one random playing card like "Q♥".
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        int rankIdx = rand.nextInt(13);
        int suitIdx = rand.nextInt(4);
        String rank = "";
        if (rankIdx == 0) rank = "A";
        else if (rankIdx >= 1 && rankIdx <= 9) rank = String.valueOf(rankIdx + 1);
        else if (rankIdx == 10) rank = "J";
        else if (rankIdx == 11) rank = "Q";
        else if (rankIdx == 12) rank = "K";

        String suit = "";
        if (suitIdx == 0) suit = "♣";
        else if (suitIdx == 1) suit = "♦";
        else if (suitIdx == 2) suit = "♥";
        else if (suitIdx == 3) suit = "♠";

        System.out.println(rank + suit);
    }
}
