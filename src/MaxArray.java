public class MaxArray {
    //    52  maxArray Write: static int maxArray(int[] a). Example: [9,3,7] → 9
    public static void main(String[] args) {
        int[] a = new int[]{2 ,4 ,5, 34, 532, 53653, 13452345};
        System.out.println(maxArray(a));
    }

    public static int maxArray(int[] a){
        int max = a[0];
        for (int i=0;i<a.length;i++){
            if (a[i]>max){
                max=a[i];
            }
        }
        return max;
    }
}
