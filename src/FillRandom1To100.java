import java.util.Random;

public class FillRandom1To100 {
    //    47  fillRandom0to100 Write: static void fillRandom0to100(int[] a, Random r) . Example: 0..100
    public static void main(String[] args) {
        int[] a = new int[100];
        Random rand = new Random();
        fillRandom0to100(a, rand);
    }

    public static void fillRandom0to100(int[] a, Random r){
        for (int i=0;i<a.length;i++){
            a[i]=r.nextInt(101);
            System.out.println(a[i]);
        }
    }
}
