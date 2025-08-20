public class CountAtLeast {
    // 93 countAtLeast - Write: static int countAtLeast(int[] a,int limit). Example: ≥60

    public static void main(String[] args) {
        int[] a = {50,60,70,40};
        System.out.println(countAtLeast(a,60));
    }

    public static int countAtLeast(int[] a,int limit){
        int count=0;
        for(int val:a) if(val>=limit) count++;
        return count;
    }
}
