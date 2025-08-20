public class IsPalindromeWord {
    public static void main(String[] args) {
//        42  isPalindromeWord Write: static boolean isPalindromeWord(String s) (loop from ends). Example: "level" → true
        System.out.println(isPalindrome("level"));

    }

    public static boolean isPalindrome(String s) {
        String rev = "";
        for (int i = s.length()-1; i>=0; i--) {
            rev += s.charAt(i);

        }System.out.println(rev);

        for(int i = 0; i < s.length()-1; i++){
            if (s.charAt(i)==rev.charAt(i)){
                return true;
            }

        }
        return false;
    }
}
