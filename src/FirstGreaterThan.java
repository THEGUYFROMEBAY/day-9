public class FirstGreaterThan {
    // 80 firstGreaterThan - Write: static int firstGreaterThan(int[] a,int limit) return index or -1. Example: first > 90

    public static void main(String[] args) {
        int[] a = {10,50,100};
        System.out.println(firstGreaterThan(a, 90));
    }

    public static int firstGreaterThan(int[] a,int limit){
        for(int i=0;i<a.length;i++){
            if(a[i]>limit) return i;
        }
        return -1;
    }
}
