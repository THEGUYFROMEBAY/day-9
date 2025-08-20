public class IndexOfFirstA {
    //     40  indexOfFirstA Write: static int indexOfFirstA(String s) loop/charAt; -1 if none. Example: "cake" → 1
    public static void main(String[] args) {
        System.out.println(indexOfFirstA("asdfasdfasdf"));
    }

    public static int indexOfFirstA(String str) {
        str = str.toLowerCase();
        return str.indexOf("a");
    }
}
