public class Avg3Write {
    //     20  average3 Write: static double average3(int a,int b,int c). Example: average3(3,5,7) → 5.0
    public static void main(String[] args) {

        System.out.println(average3(3,5,7));

    }

    public static double average3(int a, int b, int c){
        double sum = a + b + c;
        return sum/3;
    }
}
