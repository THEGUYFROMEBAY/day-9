import java.time.temporal.IsoFields;

public class RotateLeft1 {
    //     71  rotateLeft1 Write: static void rotateLeft1(int[] a) in place. Example: [1,2,3,4]→[2,3,4,1]
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        rotateleft1(arr);
    }

    public static void rotateleft1(int[] a){
        int temp = a[0];
        for (int i = 0; i < a.length; i++) a[a.length - 1] = a[i];
        a[a.length - 1] = temp;
        System.out.println(temp);

    }
}
