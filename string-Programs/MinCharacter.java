import java.util.*;
public class MinCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s1 = sc.next();
        int min = s1.length();
        String minChar = "";
        while (s1.length() > 0) {
            char c = s1.charAt(0);
            String s2 = s1.replace(c + "", "");
            int n = s1.length() - s2.length();
            if (n < min) {
                min = n;
                minChar = c + "";
            }
            s1 = s2;
        }
        System.out.println("minoccurance character:" + minChar + "=" + min);
    }
}
