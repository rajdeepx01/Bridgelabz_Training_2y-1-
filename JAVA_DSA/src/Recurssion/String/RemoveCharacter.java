package Recurssion.String;

public class RemoveCharacter {
    public static String remove(String str, char ch) {
        if (str.isEmpty()) {
            return "";
        }

        if (str.charAt(0) == ch) {
            return remove(str.substring(1), ch);
        }

        return str.charAt(0) + remove(str.substring(1), ch);
    }

    public static void main(String[] args) {
        System.out.println(remove("banana", 'a'));
    }
}
