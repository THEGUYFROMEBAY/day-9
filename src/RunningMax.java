public class RunningMax {
    // 98 runningMax - Write: static int[] runningMax(int[] a) max so far at each i. Example: [3,1,5,4]→[3,3,5,5]

    public static void main(String[] args) {
        int[] a = {3,1,5,4};
        int[] res = runningMax(a);
        for(int val : res) System.out.print(val + " ");
    }

    public static int[] runningMax(int[] a){
        int[] res = new int[a.length];
        int max=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]>max) max=a[i];
            res[i]=max;
        }
        return res;
    }
}
