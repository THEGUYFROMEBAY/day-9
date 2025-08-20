public class FirstCHar {
    //     33  firstChar Write: static char firstChar(String s) (assume len>0). Example: firstChar("cat") → 'c'
    public static void main(String[] args) {
        System.out.println(firstChar("asdfadfasdf"));
    }

    public static char firstChar(String s) {
        return s.charAt(0);
    }
}
