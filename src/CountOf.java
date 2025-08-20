public class CountOf {
    // 82 countOf - Write: static int countOf(int[] a,int t). Example: [1,2,1]→2

    public static void main(String[] args) {
        int[] a = {1,2,1};
        System.out.println(countOf(a,1));
    }

    public static int countOf(int[] a,int t){
        int count = 0;
        for(int val : a){
            if(val==t) count++;
        }
        return count;
    }
}
