public class CountSignChanges {
    // 87 countSignChanges - Write: static int countSignChanges(int[] a) negative↔non-negative. Example: [-1,2,-3,4]→3

    public static void main(String[] args) {
        int[] a = {-1,2,-3,4};
        System.out.println(countSignChanges(a));
    }

    public static int countSignChanges(int[] a){
        int count=0;
        for(int i=1;i<a.length;i++){
            if((a[i]<0 && a[i-1]>=0) || (a[i]>=0 && a[i-1]<0)) count++;
        }
        return count;
    }
}
