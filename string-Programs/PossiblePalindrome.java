import java.util.*;
public class PossiblePalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();
        for (int i = 0; i <= s.length() - 2; i++) {
            for (int j = i + 1; j <= s.length() - 1; j++) {
                if (isPalindrome(s, i, j)) {
                    System.out.println(s.substring(i, j + 1));
                }
            }
        }
    }

    public static boolean isPalindrome(String s, int st, int end) {
        int i = st;
        int j = end;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
