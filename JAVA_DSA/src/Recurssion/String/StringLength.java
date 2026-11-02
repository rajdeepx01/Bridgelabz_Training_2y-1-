package Recurssion.String;

public class StringLength {
    public static int count(String str) {
        if (str.isEmpty()) {
            return 0;
        }

        return 1 + count(str.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(count("hello"));
    }
}
