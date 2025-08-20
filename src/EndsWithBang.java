public class EndsWithBang {
    //       37  endsWithBang Write: static boolean endsWithBang(String s). Example: endsWithBang("Wow!") → true
    public static void main(String[] args) {

    }

    public static boolean endsWithBang(String word) {
        if (word.endsWith("!")) {
            return true;
        }
        return false;
    }
}
