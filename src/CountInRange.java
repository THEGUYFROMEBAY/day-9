public class CountInRange {
    // 65 countInRange - Write: static int countInRange(int[] a,int lo,int hi) inclusive. Example: count 50..80

    public static void main(String[] args) {
        int[] a = {10,50,60,70,90};
        System.out.println(countInRange(a, 50, 80));
    }

    public static int countInRange(int[] a,int lo,int hi){
        int count = 0;
        for(int val : a){
            if(val >= lo && val <= hi) count++;
        }
        return count;
    }
}
