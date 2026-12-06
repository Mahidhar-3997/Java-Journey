import java.util.*;
public class MaxCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s1 = sc.next();
        int max = 0;
        String maxChar="";
        while (s1.length() > 0) {
            char c = s1.charAt(0);
            String s2 = s1.replace(c + "", "");
            int n = s1.length() - s2.length();
            if (n > max) {
                max = n;
                maxChar = c + "";
            }
            s1 = s2;
        }
        System.out.println("max Occurance character:"+maxChar + "=" + max);
    }
}
