public class ReplaceFirstNegative {
    // 83 replaceFirstNegative - Write: static void replaceFirstNegative(int[] a) first <0 becomes 0; stop. Example: [-3,5]→[0,5]

    public static void main(String[] args) {
        int[] a = {-3,5};
        replaceFirstNegative(a);
        for(int val : a) System.out.print(val + " ");
    }

    public static void replaceFirstNegative(int[] a){
        for(int i=0;i<a.length;i++){
            if(a[i]<0){
                a[i]=0;
                break;
            }
        }
    }
}
