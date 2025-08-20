public class SumUntilNegative {
    // 63 sumUntilNegative - Write: static int sumUntilNegative(int[] a) stop at first <0 (use break). Example: [5,3,-1,9] → 8

    public static void main(String[] args) {
        int[] a = {5,3,-1,9};
        System.out.println(sumUntilNegative(a));
    }

    public static int sumUntilNegative(int[] a){
        int sum = 0;
        for(int val : a){
            if(val < 0) break;
            sum += val;
        }
        return sum;
    }
}
