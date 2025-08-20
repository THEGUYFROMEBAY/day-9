public class SumEvenIndexes {
    // 61 sumEvenIndexes - Write: static int sumEvenIndexes(int[] a) (0,2,4…). Example: [1,2,3,4] → 1+3=4

    public static void main(String[] args) {
        int[] a = {1,2,3,4};
        System.out.println(sumEvenIndexes(a));
    }

    public static int sumEvenIndexes(int[] a){
        int sum = 0;
        for(int i=0; i<a.length; i+=2){
            sum += a[i];
        }
        return sum;
    }
}
