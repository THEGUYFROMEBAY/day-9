public class DiceHistogram {
    // 96 diceHistogram - Write: static int[] diceHistogram(int[] rolls) values 1..6; freq[6]. Example: count 1..6

    public static void main(String[] args) {
        int[] rolls = {1,2,6,6,3,1};
        int[] hist = diceHistogram(rolls);
        for(int val : hist) System.out.print(val + " ");
    }

    public static int[] diceHistogram(int[] rolls){
        int[] freq = new int[6];
        for(int val:rolls) freq[val-1]++;
        return freq;
    }
}
