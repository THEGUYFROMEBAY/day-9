public class CountDigits {
    //    16  countDigits Write: static int countDigits(int n) for n≥0 (0→1). Example: countDigits(1000) → 4
    public static void main(String[] args) {

        System.out.println(countDigits(123));

    }

    public static int countDigits(int n){
        int digits = 0;
        if (n == 0){
            return 1;
        }
        while (n > 0){
            n = n / 10;
            digits++;
        }
        return digits;

    }
}
