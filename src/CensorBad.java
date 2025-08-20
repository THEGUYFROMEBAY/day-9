public class CensorBad {
    //     45  censorBad Write: static String censorBad(String s) replace "bad" (any case) with "". Example: "Bad day"→" day"
    public static void main(String[] args) {
        System.out.println(censorBad("babadaas"));
    }

    public static String censorBad(String s){
        s = s.toLowerCase();
        String bad = "bad";
        int index = s.indexOf(bad);
        if (index != -1) {
            s = s.substring(0, index) + s.substring(index + 3, s.length());
            return s;
        }
        return s;
    }
}
