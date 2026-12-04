import java.util.Scanner;

public class Palindrome {
    public static void main(String[] atrgs) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }
        if (rev.equals(s)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a Palindrome");
        }
        System.out.println("Using two pointers:");
        String s1 = sc.next();
        if (isPalindrome(s1)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }

    public static boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i <= j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
