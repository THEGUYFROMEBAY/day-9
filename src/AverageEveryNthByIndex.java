public class AverageEveryNthByIndex {
    // 60 averageEveryNthByIndex - Write: static double averageEveryNthByIndex(int[] a,int n,int start); if none → -1. Example: every 3rd

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9};
        System.out.println(averageEveryNthByIndex(a, 3, 2));
    }

    public static double averageEveryNthByIndex(int[] a,int n,int start){
        int sum = 0, count = 0;
        for(int i=start; i<a.length; i+=n){
            sum += a[i];
            count++;
        }
        return count>0 ? (double)sum/count : -1;
    }
}
