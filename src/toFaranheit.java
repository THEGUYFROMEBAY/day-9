public class toFaranheit {
    //    19  toFahrenheit Write: static double toFahrenheit(double c) (F=C*9/5+32). Example: toFahrenheit(20) → 68.0
    public static void main(String[] args) {

        System.out.println(toFarenheit(20));

    }

    public static double toFarenheit(double Celsius) {

        double f = 0;
        f = Celsius * 9/5+32;
        return f;

    }
}
