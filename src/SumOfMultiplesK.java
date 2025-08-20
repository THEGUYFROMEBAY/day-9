public class SumOfMultiplesK {
    //      57  sumMultiplesOfK Write: static int sumMultiplesOfK(int[] a,int k). Example: ([10,7,5],5) → 15
    public static void main(String[] args) {
        int[] a = new int[]{2,4,6,8,5345,3};
        System.out.println(sumMultiplesOfK(a, 3));
    }

    public static int sumMultiplesOfK(int[] a, int k) {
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
        return sum;
    }
}
