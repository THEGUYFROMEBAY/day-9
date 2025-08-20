public class KeepMultiplesOf10 {
    // 84 keepMultiplesOf10 - Write: static int[] keepMultiplesOf10(int[] a) new packed array. Example: [10,23,40]→[10,40]

    public static void main(String[] args) {
        int[] a = {10,23,40};
        int[] b = keepMultiplesOf10(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] keepMultiplesOf10(int[] a){
        int count=0;
        for(int val:a) if(val%10==0) count++;
        int[] res = new int[count];
        int idx=0;
        for(int val:a) if(val%10==0) res[idx++]=val;
        return res;
    }
}
