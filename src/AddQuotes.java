public class AddQuotes {
    //     35  addQuotes Write: static String addQuotes(String s) → "s". Example: addQuotes(Mher) → ""Mher""
    public static void main(String[] args) {
        System.out.println(addQuotes("Mher"));
    }

    public static String addQuotes(String s) {
        String newString = "\"" + s + "\"";
        return newString;
    }
}
