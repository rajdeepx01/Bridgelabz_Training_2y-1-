package Recurssion.String;

public class CountVowels {
    public static int count(String str, int index) {
        if (index == str.length()) {
            return 0;
        }

        char ch = Character.toLowerCase(str.charAt(index));

        if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
            return 1 + count(str, index + 1);
        }

        return count(str, index + 1);
    }

    public static void main(String[] args) {
        System.out.println(count("education", 0));
    }
}
