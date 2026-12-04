import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);

        }
        System.out.println("Reverse of string:" + rev);

        System.out.println("Using resursion");
        String s1 = sc.next();
        System.out.println(isReverse(s1,s1.length()-1,""));
    }

    public static String isReverse(String s, int i, String rev) {
        if (i < 0) {
            return rev;
        }

        return isReverse(s, i - 1, rev += s.charAt(i));
    }
}
