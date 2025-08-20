public class CountEvens {
    //      55  countEvens Write: static int countEvens(int[] a). Example: [2,5,8] → 2
    public static void main(String[] args) {
        int[] a = new int[]{2,4,6,8,5345,3};
        System.out.println(countEvens(a));

    }

    public static int countEvens(int[] a) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
