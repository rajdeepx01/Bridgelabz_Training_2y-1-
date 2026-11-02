package Recurssion.String;

public class ReplaceCharacter {
    public static String replace(String str) {
        if (str.isEmpty()) {
            return "";
        }

        if (str.charAt(0) == 'a') {
            return "b" + replace(str.substring(1));
        }

        return str.charAt(0) + replace(str.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(replace("banana"));
    }
}
