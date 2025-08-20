public class CountMultiplesOfK {
    //    56  countMultiplesOfK Write: static int countMultiplesOfK(int[] a,int k) (k>0). Example: ([10,7,5],5) → 2
    public static void main(String[] args) {
        int[] a = new int[]{2,4,6,8,5345,3};
        System.out.println(countMultiplesOfK(a, 3));
    }

    public static int countMultiplesOfK(int[] a, int k){
        int count = 0;
        for(int i = 0; i < a.length; i++){
            if (a[i]%k == 0){
                count++;
            }
        }
        return count;
    }
}
