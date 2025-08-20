public class RaiseMinToFloor {
    // 67 raiseMinToFloor - Write: static void raiseMinToFloor(int[] a,int floor) any value<floor becomes floor. Example: floor=40

    public static void main(String[] args) {
        int[] a = {10,50,30};
        raiseMinToFloor(a,40);
        for(int val : a) System.out.print(val + " ");
    }

    public static void raiseMinToFloor(int[] a,int floor){
        for(int i=0;i<a.length;i++){
            if(a[i]<floor) a[i]=floor;
        }
    }
}
