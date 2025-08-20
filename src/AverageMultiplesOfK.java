public class AverageMultiplesOfK {
    //       58  averageMultiplesOfK Write: static double averageMultiplesOfK(int[] a,int k); if none → -1. Example: returns average
    public static void main(String[] args) {
        int[] a = new int[]{2,4,6,8,5345,3};
        averageMultipleOfK(a, 3);
    }

    public static double averageMultipleOfK(int[] a, int k) {
        int count = 0;
        int sum = 0;
        for(int i = 0; i < a.length; i++){
            if (a[i]%k == 0){
                count++;
            }
        }
        for (int i = count; i >= 0; i--){
            sum = sum + k;
        }
        return sum / a.length;
    }
}
