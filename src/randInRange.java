import java.util.Random;

public class randInRange {
    //     29  randInRange Write: static int randInRange(Random r,int lo,int hi) inclusive. Example: randInRange(r,5,9) → one of 5..9
    public static void main(String[] args) {
        Random rand = new Random();
        System.out.println(randInRange(rand, 5, 9));

    }

    public static int randInRange(Random r, int lo, int hi){
        int choice = r.nextInt(lo, hi);
        if (choice < hi && choice > lo){
            return 1;
        }
        return 0;
    }
}