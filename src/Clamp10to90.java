public class Clamp10to90 {
    // 94 clamp10to90 - Write: static void clamp10to90(int[] a) <10→10, >90→90. Example: …

    public static void main(String[] args) {
        int[] a = {5,15,100};
        clamp10to90(a);
        for(int val : a) System.out.print(val + " ");
    }

    public static void clamp10to90(int[] a){
        for(int i=0;i<a.length;i++){
            if(a[i]<10) a[i]=10;
            else if(a[i]>90) a[i]=90;
        }
    }
}
