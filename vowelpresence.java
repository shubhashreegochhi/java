public class vowelpresence {
    public static void main(String[] args) {
        String str = "Syhfd";
        boolean hasVowel = false;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                hasVowel = true;
                break;
            }
        }
        if (hasVowel) {
            System.out.println("vowel is present in the string.");
        } else {
            System.out.println("vowel is not present in the string.");
        }
    }
}
