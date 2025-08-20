public class AverageArray {
    //      50  averageArray Write: static double averageArray(int[] a) as double, handle len>0. Example: [2,4,6] → 4.0
    public static void main(String[] args) {
        int[] a = new int[]{2 ,4 ,6};
        System.out.println(averageArray(a));
    }

    public static double averageArray(int[] a){
        int sum = 0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        } int avg = sum/a.length;
        return avg;

    }
}
