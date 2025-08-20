public class reverse4 {
    //      41  reverse4 Write: static String reverse4(String s) assume len=4, build reversed. Example: "code"→"edoc"
    public static void main(String[] args) {
        System.out.println(reverse4("code"));
    }

    public static String reverse4(String s){
        String rev = ""+s.charAt(s.length()-1)+s.charAt(2)+s.charAt(1)+s.charAt(0);
        return rev;

    }
}
