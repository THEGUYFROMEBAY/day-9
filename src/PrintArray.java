public class PrintArray {
    //    48  printArray Write: static void printArray(int[] a) one line, spaces, end newline. Example: prints "3 7 0 10"
    public static void main(String[] args) {
        int[] a = new int[]{2, 5, 1 ,4 ,2 ,5 ,4};
        printArray(a);
    }

    public static void printArray(int[] a){
        for (int i = 0; i < a.length; i++){
            System.out.print(a[i] + " ");
        }
    }
}
