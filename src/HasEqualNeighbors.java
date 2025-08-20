public class HasEqualNeighbors {
    // 79 hasEqualNeighbors - Write: static boolean hasEqualNeighbors(int[] a) any a[i]==a[i+1]. Example: [3,3,1]→true

    public static void main(String[] args) {
        int[] a = {3,3,1};
        System.out.println(hasEqualNeighbors(a));
    }

    public static boolean hasEqualNeighbors(int[] a){
        for(int i=0;i<a.length-1;i++){
            if(a[i]==a[i+1]) return true;
        }
        return false;
    }
}
