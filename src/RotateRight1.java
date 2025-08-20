public class RotateRight1 {
    // 70 rotateRight1 - Write: static void rotateRight1(int[] a) in place. Example: [1,2,3,4]→[4,1,2,3]

    public static void main(String[] args) {
        int[] a = {1,2,3,4};
        rotateRight1(a);
        for(int val : a) System.out.print(val + " ");
    }

    public static void rotateRight1(int[] a){
        if(a.length==0) return;
        int last = a[a.length-1];
        for(int i=a.length-1;i>0;i--){
            a[i] = a[i-1];
        }
        a[0] = last;
    }
}
