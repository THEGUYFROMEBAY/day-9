public class PerimeterRectWrite {
    //     21  perimeterRect Write: static int perimeterRect(int w,int h). Example: perimeterRect(3,4) → 14
    public static void main(String[] args) {
        System.out.println(perimeterRect(4, 3));
    }

    public static int perimeterRect(int w, int h){
        int perimeter = (w + h) * 2;
        return perimeter;
    }
}