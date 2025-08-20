public class RoundDownTo5 {
    // 92 roundDownTo5 - Write: static void roundDownTo5(int[] a) each a[i]-=(a[i]%5). Example: 43→40

    public static void main(String[] args) {
        int[] a = {43,47,52};
        roundDownTo5(a);
        for(int val : a) System.out.print(val + " ");
    }

    public static void roundDownTo5(int[] a){
        for(int i=0;i<a.length;i++) a[i]-=a[i]%5;
    }
}
