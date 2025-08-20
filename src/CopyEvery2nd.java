public class CopyEvery2nd {
    // 88 copyEvery2nd - Write: static int[] copyEvery2nd(int[] a) indexes 0,2,4,… Example: [9,8,7,6,5]→[9,7,5]

    public static void main(String[] args) {
        int[] a = {9,8,7,6,5};
        int[] b = copyEvery2nd(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] copyEvery2nd(int[] a){
        int len=(a.length+1)/2;
        int[] res = new int[len];
        int idx=0;
        for(int i=0;i<a.length;i+=2) res[idx++]=a[i];
        return res;
    }
}
