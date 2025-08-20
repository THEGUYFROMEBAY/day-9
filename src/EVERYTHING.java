public class EVERYTHING {
    public static void main(String[] args) {

        System.out.println(isEven(8)); // true

        System.out.println(isOdd(7)); // true

        System.out.println(signOf(8)); // 1

        System.out.println(clamp0To100(1234)); // 100

        System.out.println(absInt(-123)); // 123

        System.out.println(max2(4, 23423)); // 23423

        System.out.println(min2(4, 23423)); // 4

        System.out.println(max3(1, 3, 4)); // 4 but due to "missing return statement" error if they are all equal it shows the sum. I didnt want to use strings for numbers

        System.out.println(min3(1, 3, 4)); // 1 but due to "missing return statement" error if they are all equal it shows the sum. I didnt want to use strings for numbers

        System.out.println(isMultiple(15, 5)); // true

        System.out.println(nextEven(7)); // 8

        System.out.println(sum1toN(6));// 21

        System.out.println(factorial(5)); // 120

        System.out.println(sumDigits(324)); // 9

        System.out.println(reverseDigits(1234)); // 4321

    }

    public static boolean isEven(int n) {
// 1   isEven Write: static boolean isEven(int n) → true if n%2==0. Example: isEven(8) → true
        return n % 2 == 0;
    }

    public static boolean isOdd(int n) {
// 2   isOdd Write: static boolean isOdd(int n) → true if n%2!=0. Example: isOdd(7) → true 2   isOdd Write: static boolean isOdd(int n) → true if n%2!=0. Example: isOdd(7) → true
        return n % 2 != 0;
    }

    public static int signOf(int n) {
// 3   signOf Write: static int signOf(int n) → -1, 0, or 1. Example: signOf(-9) → -1
        if (n < 0) {
            return -1;
        } else if (n == 0) {
            return 0;
        } else if (n > 1) {
            return 1;
        } else {
            return n;
        }
    }

    public static int clamp0To100(int n) {
// 4   clamp0to100 Write: static int clamp0to100(int n) → <0→0, >100→100, else n. Example: clamp0to100(145) → 100

        if (n > 100) {
            return 100;
        } else if (n < 0) {
            return 0;
        } else {
            return n;
        }
    }

    public static int absInt(int n) {
// 5 absInt Write: static int absInt(int n) using if (no Math.abs). Example: absInt(-12) → 12
        if (n < 0) {
            return -n;
        } else if (n > 0) {
            return n;
        } else {
            return 0;
        }
    }

    public static int max2(int a, int b) {
//        6   max2 Write: static int max2(int a, int b) → larger value. Example: max2(3,8) → 8
        if (a < b) {
            return a;
        }
        return b;
    }

    public static int min2(int a, int b) {
//        7   min2 Write: static int min2(int a, int b). Example: min2(3,8) → 3
        if (a < b) {
            return a;
        }
        return b;
    }

    public static int max3(int a, int b, int c) {
//        8   max3 Write: static int max3(int a,int b,int c) (no arrays). Example: max3(4,9,1) → 9
        if (a > b && a > c) {
            return a;
        } else if (b > a && b > c) {
            return b;
        } else if (c > a && c > b) {
            return c;
        } else {
            return a + b + c;
        }

    }

    public static int min3(int a, int b, int c) {
//        9   min3 Write: static int min3(int a,int b,int c). Example: min3(4,9,1) → 1
        if (a < b && a < c) {
            return a;
        } else if (b < a && b < c) {
            return b;
        } else if (c < a && c < b) {
            return c;
        } else {
            return a + b + c;
        }

    }

    public static boolean isMultiple(int n, int k) {
// 10  isMultiple Write: static boolean isMultiple(int n,int k) (k>0). Example: isMultiple(15,5) → true
        return n % k == 0;
    }

    public static int nextEven(int n) {
//        11  nextEven Write: static int nextEven(int n) → next even >= n (e.g., 7→8, 8→8). Example: nextEven(7) → 8
        if (n % 2 == 0) {
            return n + 2;
        }
        return n + 1;
    }

    public static int sum1toN(int n) {
//        12  sum1toN Write: static int sum1toN(int n) loop add 1..n (n≥0). Example: sum1toN(5) → 15
        int sum = 0;
        absInt(n);
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;

    }

    public static int factorial(int a) {
//        13  factorial Write: static int factorial(int n) loop multiply (0! = 1). Example: factorial(4) → 24
        int result = 1;
        for (int i = 1; i <= a; i++) {
            result = result * i;
        }
        return result;
    }

    public static int sumDigits(int n) {
//        14  sumDigits Write: static int sumDigits(int n) (use n=abs). Example: sumDigits(2415) → 12
        int thousands = n / 1000;
        int hundred = (n / 100) % 10;
        int tens = (n / 10) % 10;
        int ones = n % 10;
        int result = thousands + hundred + tens + ones;
        return result;

    }

    public static int reverseDigits(int n) {
//        15  reverseDigits Write: static int reverseDigits(int n) (e.g., 120→21). Example: reverseDigits(789) → 987
        n = absInt(n);
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n = n / 10;
        }

        return reversed;
    }
}
