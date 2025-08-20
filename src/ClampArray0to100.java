public class ClampArray0to100 {
    // 66 clampArray0to100 - Write: static void clampArray0to100(int[] a) edit in place. Example: <0→0, >100→100

    public static void main(String[] args) {
        int[] a = {-10,50,150};
        clampArray0to100(a);
        for(int val : a) System.out.print(val + " ");
    }

    public static void clampArray0to100(int[] a){
        for(int i=0;i<a.length;i++){
            if(a[i]<0) a[i]=0;
            else if(a[i]>100) a[i]=100;
        }
    }
}
