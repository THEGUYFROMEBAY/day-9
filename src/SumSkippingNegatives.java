public class SumSkippingNegatives {
    // 64 sumSkippingNegatives - Write: static int sumSkippingNegatives(int[] a) skip <0 (continue). Example: [5,-3,2] → 7

    public static void main(String[] args) {
        int[] a = {5,-3,2};
        System.out.println(sumSkippingNegatives(a));
    }

    public static int sumSkippingNegatives(int[] a){
        int sum = 0;
        for(int val : a){
            if(val < 0) continue;
            sum += val;
        }
        return sum;
    }
}
