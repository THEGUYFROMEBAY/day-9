public class SumSecondHalf {
    // 78 sumSecondHalf - Write: static int sumSecondHalf(int[] a) n/2..n-1. Example: n=6 → sum indexes 3..5

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};
        System.out.println(sumSecondHalf(a));
    }

    public static int sumSecondHalf(int[] a){
        int sum = 0;
        for(int i=a.length/2;i<a.length;i++){
            sum += a[i];
        }
        return sum;
    }
}
