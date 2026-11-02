package Recurssion.String;

public class CompareStrings {
    public static boolean check(String s1, String s2) {
        if (s1.isEmpty() && s2.isEmpty()) {
            return true;
        }

        if (s1.isEmpty() || s2.isEmpty()) {
            return false;
        }

        if (s1.charAt(0) != s2.charAt(0)) {
            return false;
        }

        return check(s1.substring(1), s2.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(check("java", "java"));
    }
}
