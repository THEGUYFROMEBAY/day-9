public class Differences {
    // 73 differences - Write: static int[] differences(int[] a) length n-1 with a[i+1]-a[i]. Example: [3,5,10]→[2,5]

    public static void main(String[] args) {
        int[] a = {3,5,10};
        int[] b = differences(a);
        for(int val : b) System.out.print(val + " ");
    }

    public static int[] differences(int[] a){
        int[] res = new int[a.length-1];
        for(int i=0;i<a.length-1;i++){
            res[i] = a[i+1]-a[i];
        }
        return res;
    }
}
