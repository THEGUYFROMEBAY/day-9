public class CircleAreaApprox {
    //      23  circleAreaApprox Write: static double circleAreaApprox(double r) (π≈3.14159). Example: circleAreaApprox(2) → 12.56…
    public static void main(String[] args) {
        System.out.println(circleAreaApprox(2));
    }

    public static double circleAreaApprox(double r){
        double pi = 3.14159;
        double area = pi * r * r;
        return area;
    }
}
