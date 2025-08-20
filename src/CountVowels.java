public class CountVowels {
//     39  countVowels Write: static int countVowels(String s) (aeiou, ignore case). Example: countVowels("Banana") → 3
    public static void main(String[] args) {
        System.out.println(countVowels("SDFASasdfkjlasdfeiuo"));
    }

    public static int countVowels(String str) {
        int count = 0;
        String vowels = "aeiou";
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            if (vowels.indexOf(str.charAt(i)) != -1) {
                count++;
            }

        }
        return count;
    }
}
