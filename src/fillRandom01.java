import java.util.Random;

public class fillRandom01 {
    //    46  fillRandom01 Write: static void fillRandom01(int[] a, Random r) → 0..1. Example: a becomes like 0 1 1 0…
    public static void main(String[] args) {
        Random rand = new Random();
        int[] a =  new int[]{2, 4,2, 4};
        fillRandom(a, rand);
    }

    public static void fillRandom(int[] a, Random r){
        for (int i = 0; i<a.length; i++) {
            a[i] = r.nextInt(2);
            System.out.println(a[i]);
        }


    }
}
