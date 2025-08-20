public class ReverseCopy {
    // 69 reverseCopy - Write: static int[] reverseCopy(int[] a) returns new reversed array. Example: [1,2,3]→[3,2,1]

    public static void main(String[] args) {
        int[] a = {1,2,3};
        int[] b = reverseCopy(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] reverseCopy(int[] a){
        int[] res = new int[a.length];
        for(int i=0;i<a.length;i++){
            res[i] = a[a.length-1-i];
        }
        return res;
    }
}
