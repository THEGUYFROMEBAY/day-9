import java.util.Random;

public class RandLowerLetter {
//      30  randLowerLetter Write: static char randLowerLetter(Random r) → 'a'..'z'. Example: 'm'
    public static void main(String[] args) {
        Random rand = new Random();
        System.out.println(randLowerLetter(rand));

    }

    public static char randLowerLetter(Random r) {
        char letter = (char) ('a' + r.nextInt(26));
        return letter;
    }
}
