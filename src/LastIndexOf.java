public class LastIndexOf {
    // 81 lastIndexOf - Write: static int lastIndexOf(int[] a,int t) search from end. Example: [1,2,1], t=1 → 2

    public static void main(String[] args) {
        int[] a = {1,2,1};
        System.out.println(lastIndexOf(a,1));
    }

    public static int lastIndexOf(int[] a,int t){
        for(int i=a.length-1;i>=0;i--){
            if(a[i]==t) return i;
        }
        return -1;
    }
}
