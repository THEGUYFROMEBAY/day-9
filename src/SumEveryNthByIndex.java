public class SumEveryNthByIndex {
    // 59 sumEveryNthByIndex - Write: static int sumEveryNthByIndex(int[] a,int n,int start) (e.g., every 3rd from index 2). Example: indexes 2,5,8…

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9};
        System.out.println(sumEveryNthByIndex(a, 3, 2));
    }

    public static int sumEveryNthByIndex(int[] a,int n,int start){
        int sum = 0;
        for(int i=start; i<a.length; i+=n){
            sum += a[i];
        }
        return sum;
    }
}
