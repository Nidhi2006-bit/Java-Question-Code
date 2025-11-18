public class CharacterCheck {
    public static void main(String[] args) {
        char ch = '#';
        String result;

        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                result = "Vowel";
            } else {
                result = "Consonant";
            }
        } else if (ch >= '0' && ch <= '9') {
            result = "Digit";
        } else {
            result = "Special Symbol";
        }

        System.out.println("Character is: " + result);
    }
}
