public class IsInsideRange {
    //     24  isInsideRange Write: static boolean isInsideRange(int x,int lo,int hi) inclusive. Example: isInsideRange(7,5,10) → true
    public static void main(String[] args) {

    }

    public static boolean isInsideRange(int x, int lo, int hi){
        if(x >= lo && x <= hi){
            return true;
        }
        return false;
    }
}
