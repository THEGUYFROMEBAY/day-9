import java.util.Random;

public class RandDie {
    //      27  randDie Write: static int randDie(Random r) → 1..6. Example: 1..6
    public static void main(String[] args) {
        Random r = new Random();
        System.out.println(randDie(r));
    }

    public static int randDie(Random r){
        return r.nextInt(1, 7);
    }
}
