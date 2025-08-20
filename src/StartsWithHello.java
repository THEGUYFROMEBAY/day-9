public class StartsWithHello {
//        36  startsWithHello Write: static boolean startsWithHello(String s). Example: true for "Hello world"
    public static void main(String[] args) {
        System.out.println(startsWithHello("Hello world is my name"));
    }

    public static boolean startsWithHello(String s){
        if (s.startsWith("Hello world")){
            return true;
        }
        return false;
    }
}
