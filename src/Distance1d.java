import java.util.Random;

public class Distance1d {
    //  26  randInt01Write: static int randInt01(Random r) → 0..1. Example: returns 0 or 1
    public static void main(String[] args) {
        Random r = new Random();

        System.out.println(randInt01(r));
    }

    public static int randInt01(Random r){
        return r.nextInt(2);
    }
}
