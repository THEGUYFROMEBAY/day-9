public class FlipsCount {
    // 97 flipsCount - Write: static int[] flipsCount(String[] flips) flips "H"/"T"; return [hCount,tCount]. Example: ["H","T","H"]→[2,1]

    public static void main(String[] args) {
        String[] flips = {"H","T","H"};
        int[] counts = flipsCount(flips);
        for(int val : counts) System.out.print(val + " ");
    }

    public static int[] flipsCount(String[] flips){
        int h=0, t=0;
        for(String s:flips){
            if(s.equals("H")) h++;
            else if(s.equals("T")) t++;
        }
        return new int[]{h,t};
    }
}
