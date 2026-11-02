package Recurssion.String;

public class CountCharacter {
    public static int count(String str, char ch, int index) {
        if (index == str.length()) {
            return 0;
        }

        if (str.charAt(index) == ch) {
            return 1 + count(str, ch, index + 1);
        }

        return count(str, ch, index + 1);
    }

    public static void main(String[] args) {
        System.out.println(count("banana", 'a', 0));
    }
}
