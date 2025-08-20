public class countZeros {
    //     54  countZeros Write: static int countZeros(int[] a). Example: [0,3,0] → 2
    public static void main(String[] args) {
        int[] a = new int[]{1,2,3,4,5,3,56,6,4,6,4,7,0,7,6,7,8,};
        System.out.println(countZeros(a));
    }

    public static int countZeros(int[] n) {
        int count = 0;
        for (int i = 0; i < n.length; i++) {
            if (n[i] == 0) {
                count++;
            }
        }
        return count;
    }
}
