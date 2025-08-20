public class JoinWithSpace {
    //    44  joinWithSpace Write: static String joinWithSpace(String a,String b) → "a b". Example: joinWithSpace("hi","there") →
    public static void main(String[] args) {
        System.out.println(joinWithSpace("hi", "There"));
    }

    public static String joinWithSpace(String a, String b){
        String newStr = ""+a+" "+b;
        return newStr;
    }
}
