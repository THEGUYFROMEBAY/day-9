public class BalanceIndex {
    // 100 balanceIndex - Write: static int balanceIndex(int[] a) left sum == right sum else -1. Example: [1,2,3,3]→2

    public static void main(String[] args) {
        int[] a = {1,2,3,3};
        System.out.println(balanceIndex(a));
    }

    public static int balanceIndex(int[] a){
        int total=0, left=0;
        for(int val:a) total+=val;
        for(int i=0;i<a.length;i++){
            total-=a[i];
            if(left==total) return i;
            left+=a[i];
        }
        return -1;
    }
}
