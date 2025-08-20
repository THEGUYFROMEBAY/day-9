public class ReplaceSpaces {
    //        38  replaceSpaces Write: static String replaceSpaces(String s) → spaces→'_' . Example: "a b"→"a_b"
    public static void main(String[] args) {
        System.out.println(replaceSpace("asdf asdf asfd asdf asdf"));
    }

    public static String replaceSpace(String str) {
        str = str.replace(" ", "_");
        return str;
    }
}
