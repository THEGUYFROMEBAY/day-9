public class ToTitleSimple {
    //    43  toTitleSimple Write: static String toTitleSimple(String s) first char uppercase, rest lowercase (assume len>0). 
    public static void main(String[] args) {
        System.out.println(toTitleSimple("asdfasdfAA"));
    }

    public static String toTitleSimple(String s) {
        s = s.toLowerCase();
        String first = s.charAt(0) + "";
        first = first.toUpperCase();
        String newstr = first + s + "";
        return newstr;
    }
}

