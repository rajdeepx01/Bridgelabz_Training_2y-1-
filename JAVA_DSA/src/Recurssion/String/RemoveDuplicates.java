package Recurssion.String;

public class RemoveDuplicates {
    public static String remove(String str, String result) {
        if (str.isEmpty()) {
            return result;
        }

        char ch = str.charAt(0);

        if (result.indexOf(ch) == -1) {
            result = result + ch;
        }

        return remove(str.substring(1), result);
    }

    public static void main(String[] args) {
        System.out.println(remove("programming", ""));
    }
}
