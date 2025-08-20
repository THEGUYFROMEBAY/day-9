public class SumArray {
    //    49  sumArray Write: static int sumArray(int[] a). Example: [2,4,5] → 11
    public static void main(String[] args) {
        int[] a = new int[]{2 ,4 ,5};
        System.out.println(sumArray(a));
    }

    public static int sumArray(int[] a){
        int sum = 0;
        for(int i = 0; i < a.length; i++){
            sum += a[i];
        }
        return sum;
    }
}
