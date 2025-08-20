public class SumOddIndexes {
    // 62 sumOddIndexes - Write: static int sumOddIndexes(int[] a) (1,3,5…). Example: [1,2,3,4] → 2+4=6

    public static void main(String[] args) {
        int[] a = {1,2,3,4};
        System.out.println(sumOddIndexes(a));
    }

    public static int sumOddIndexes(int[] a){
        int sum = 0;
        for(int i=1; i<a.length; i+=2){
            sum += a[i];
        }
        return sum;
    }
}
