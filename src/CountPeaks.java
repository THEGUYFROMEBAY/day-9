public class CountPeaks {
    // 76 countPeaks - Write: static int countPeaks(int[] a) a[i] > both neighbors. Example: [2,5,3,6,4]→2

    public static void main(String[] args) {
        int[] a = {2,5,3,6,4};
        System.out.println(countPeaks(a));
    }

    public static int countPeaks(int[] a){
        int count = 0;
        for(int i=1;i<a.length-1;i++){
            if(a[i]>a[i-1] && a[i]>a[i+1]) count++;
        }
        return count;
    }
}
