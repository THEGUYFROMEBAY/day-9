import java.util.Random;

public class CoinFlipWrite {
    //    28  coinFlip Write: static String coinFlip(Random r) → "H" or "T". Example: coinFlip(r) → "H"
    public static void main(String[] args) {
        Random rand = new Random();
        System.out.println(coinFlip(rand));
    }

    public static String coinFlip(Random r){
        String[] options = new String[]{"Heads", "tails"};
        int choice = r.nextInt(2);
        return options[choice];

    }
}
