import java.util.*;

public class ReplaceUnderScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        char[] a = s.toCharArray();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (a[i] == 'a' || a[i] == 'e' || a[i] == 'i' || a[i] == 'o' || a[i] == 'u') {
                count++;
            }
        }
        if (count >= 3) {
            for (int i = 0; i < s.length(); i++) {
                if (a[i] == 'a' || a[i] == 'e' || a[i] == 'i' || a[i] == 'o' || a[i] == 'u') {
                    a[i] = '_';
                }
            }
        }
        System.out.println(a);
    }
}