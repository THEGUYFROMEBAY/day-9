public class CountIncreases {
    // 75 countIncreases - Write: static int countIncreases(int[] a) times a[i]>a[i-1]. Example: [1,2,2,5]→2

    public static void main(String[] args) {
        int[] a = {1,2,2,5};
        System.out.println(countIncreases(a));
    }

    public static int countIncreases(int[] a){
        int count = 0;
        for(int i=1;i<a.length;i++){
            if(a[i]>a[i-1]) count++;
        }
        return count;
    }
}
