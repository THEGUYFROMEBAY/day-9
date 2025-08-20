public class CopySecondHalf {
    // 99 copySecondHalf - Write: static int[] copySecondHalf(int[] a) n/2..n-1. Example: len 7 → copy 3..6

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7};
        int[] b = copySecondHalf(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] copySecondHalf(int[] a){
        int start = a.length/2;
        int len = a.length-start;
        int[] res = new int[len];
        for(int i=0;i<len;i++) res[i]=a[start+i];
        return res;
    }
}
