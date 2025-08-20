public class IndexOfMaxFirst {
    //     53  indexOfMaxFirst Write: static int indexOfMaxFirst(int[] a) first largest index. Example: [5,9,9,1] → 1
    public static void main(String[] args) {
        int[] a = new int[]{2, 4, 5, 34, 532, 53653, 13452345, 13452345, 13452345, 3134};
        System.out.println(indexOfMaxFirst(a));
    }

    public static int indexOfMaxFirst(int[] a) {
        int max = a[0];
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
                index = i;
            }
        }
        return index;

    }
}
