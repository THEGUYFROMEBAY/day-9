public class CopyPositivesFront {
    // 72 copyPositivesFront - Write: static int[] copyPositivesFront(int[] a) keep order, others dropped; new array exact size. Example: [-1,5,0,2]→[5,2]

    public static void main(String[] args) {
        int[] a = {-1,5,0,2};
        int[] b = copyPositivesFront(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] copyPositivesFront(int[] a){
        int count = 0;
        for(int val:a) if(val>0) count++;
        int[] res = new int[count];
        int idx = 0;
        for(int val:a) if(val>0) res[idx++] = val;
        return res;
    }
}
