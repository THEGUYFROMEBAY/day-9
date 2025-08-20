public class DigitHistogram {
    // 95 digitHistogram - Write: static int[] digitHistogram(int[] a) a contains 0..9; freq[10]. Example: prints counts per digit

    public static void main(String[] args) {
        int[] a = {0,1,2,2,3,3,3};
        int[] hist = digitHistogram(a);
        for(int val : hist) System.out.print(val + " ");
    }

    public static int[] digitHistogram(int[] a){
        int[] freq = new int[10];
        for(int val:a) freq[val]++;
        return freq;
    }
}
