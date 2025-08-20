public class SumBetween {
    // 86 sumBetween - Write: static int sumBetween(int[] a,int L,int R) inclusive. Example: sum indexes 2..5

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6};
        System.out.println(sumBetween(a,2,5));
    }

    public static int sumBetween(int[] a,int L,int R){
        int sum=0;
        for(int i=L;i<=R && i<a.length;i++) sum+=a[i];
        return sum;
    }
}
