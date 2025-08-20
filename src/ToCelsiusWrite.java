public class ToCelsiusWrite {
//     18  toCelsius Write: static double toCelsius(double f) (C=(F-32)*5/9). Example: toCelsius(68) → 20.0
    public static void main(String[] args) {

        System.out.println(toCelsius(68));

    }
    public static double toCelsius(double f) {
        double celsius = 0;
        celsius = (f - 32) * 5 / 9;
        return celsius;
    }
}
