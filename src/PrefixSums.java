public class PrefixSums {
    // 74 prefixSums - Write: static int[] prefixSums(int[] a) running sums. Example: [2,4,1]→[2,6,7]

    public static void main(String[] args) {
        int[] a = {2,4,1};
        int[] b = prefixSums(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] prefixSums(int[] a){
        int[] res = new int[a.length];
        int sum = 0;
        for(int i=0;i<a.length;i++){
            sum += a[i];
            res[i] = sum;
        }
        return res;
    }
}
