import java.util.*;

public class SecondMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s1 = sc.next();
        int min1 = s1.length();
        int min2 = s1.length();
        String minChar1 = "";
        String minChar2 = "";
        while (s1.length() > 0) {
            char c = s1.charAt(0);
            String s2 = s1.replace(c + "", "");
            int n = s1.length() - s2.length();
            if (n < min1) {
                min2 = min1;
                min1 = n;
                minChar2 = minChar1;
                minChar1 = c + "";
            } else if (n < min2 && n != min1) {
                min2 = n;
                minChar2 = c + "";
            }
            s1 = s2;
        }
        System.out.println(minChar2 + "=" + min2);
    }
}
