public class AvgNonMultiplesOf3 {
    // 85 avgNonMultiplesOf3 - Write: static double avgNonMultiplesOf3(int[] a) none→-1. Example: if all multiples → -1

    public static void main(String[] args) {
        int[] a = {3,6,7,9};
        System.out.println(avgNonMultiplesOf3(a));
    }

    public static double avgNonMultiplesOf3(int[] a){
        int sum=0, count=0;
        for(int val:a){
            if(val%3!=0){ sum+=val; count++; }
        }
        return count>0 ? (double)sum/count : -1;
    }
}
