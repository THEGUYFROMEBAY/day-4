public class Horoscope {
    //50. Personal Horoscope – quirky daily message by zodiac sign.
    public static void main(String[] args) {
        String sign = "leo";
        String msg = "";
        if (sign.equals("aries")) msg = "Aries, go for it today!";
        else if (sign.equals("taurus")) msg = "Taurus, steady wins the race.";
        else if (sign.equals("gemini")) msg = "Gemini, speak your mind.";
        else if (sign.equals("cancer")) msg = "Cancer, home brings joy.";
        else if (sign.equals("leo")) msg = "Leo, bold moves pay off today!";
        else if (sign.equals("virgo")) msg = "Virgo, details matter now.";
        else if (sign.equals("libra")) msg = "Libra, seek balance.";
        else if (sign.equals("scorpio")) msg = "Scorpio, power is yours.";
        else if (sign.equals("sagittarius")) msg = "Sagittarius, explore something new.";
        else if (sign.equals("capricorn")) msg = "Capricorn, climb higher.";
        else if (sign.equals("aquarius")) msg = "Aquarius, think different.";
        else if (sign.equals("pisces")) msg = "Pisces, dreams guide you.";
        else msg = "Unknown sign.";
        System.out.println(msg);
    }
}
