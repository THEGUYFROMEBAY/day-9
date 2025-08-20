public class CopyEvery3rd {
    // 89 copyEvery3rd - Write: static int[] copyEvery3rd(int[] a) indexes 2,5,8,… Example: …

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9};
        int[] b = copyEvery3rd(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] copyEvery3rd(int[] a){
        int len = (a.length-2+2)/3; // ceil((n-2)/3)
        if(len<0) len=0;
        int[] res = new int[len];
        int idx=0;
        for(int i=2;i<a.length;i+=3) res[idx++]=a[i];
        return res;
    }
}
