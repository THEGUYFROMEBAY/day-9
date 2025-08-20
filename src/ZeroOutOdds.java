public class ZeroOutOdds {
    // 68 zeroOutOdds - Write: static void zeroOutOdds(int[] a) keep evens. Example: [3,4,5]→[0,4,0]

    public static void main(String[] args) {
        int[] a = {3,4,5};
        zeroOutOdds(a);
        for(int val : a) System.out.print(val + " ");
    }

    public static void zeroOutOdds(int[] a){
        for(int i=0;i<a.length;i++){
            if(a[i]%2!=0) a[i]=0;
        }
    }
}
