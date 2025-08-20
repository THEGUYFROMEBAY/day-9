public class MinArray {
    //    51  minArray Write: static int minArray(int[] a) assume len>0. Example: [9,3,7] → 3
    public static void main(String[] args) {
        int[] a = new int[]{2 ,4 ,5};
        System.out.println(minArray(a));
    }

    public  static int minArray(int[] a){
        int currentSmallest = a[0];
        for (int i = 0; i<a.length; i++){
            if (a[i] < currentSmallest) {
                currentSmallest = a[i];
            }
        }
        return currentSmallest;
    }
}
