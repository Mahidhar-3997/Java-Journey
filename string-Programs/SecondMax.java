import java.util.*;
public class SecondMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String :");
        String s1 = sc.next();
        int max1 = 0;
        int max2 = 0;
        String maxChar1 = "";
        String maxChar2 = "";
        while (s1.length() > 0) {
            char c = s1.charAt(0);
            String s2 = s1.replace(c + "", "");
            int n = s1.length() - s2.length();
            if (n > max1) {
                max2 = max1;
                max1 = n;
                maxChar2 = maxChar1;
                maxChar1 = c + "";
            } else if (n > max2 && n < max1) {
                max2 = n;
                maxChar2 = c + "";
            }
            s1 = s2;
        }
        System.out.println(maxChar2 + "=" + max2);
    }
}
