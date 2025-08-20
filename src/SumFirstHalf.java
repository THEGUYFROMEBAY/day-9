public class SumFirstHalf {
    // 77 sumFirstHalf - Write: static int sumFirstHalf(int[] a) 0..n/2-1. Example: n=6 → sum indexes 0..2

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};
        System.out.println(sumFirstHalf(a));
    }

    public static int sumFirstHalf(int[] a){
        int sum = 0;
        for(int i=0;i<a.length/2;i++){
            sum += a[i];
        }
        return sum;
    }
}
