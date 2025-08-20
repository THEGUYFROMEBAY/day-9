public class IsLeapLight {
    //     17  isLeapLite Write: static boolean isLeapLite(int year) (divisible by 4). Example: isLeapLite(2024) → true
    public static void main(String[] args) {

        System.out.println(isLeapLite(12341343));

    }

    public static boolean isLeapLite(int year){
        if (year % 4 == 0) return true;
        return false;
    }
}
