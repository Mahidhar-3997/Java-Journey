import java.util.*;
public class OccuranceOfEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();
        String s1 = "";
        while(s.length()>0) {
            char c = s.charAt(0);
            s1 = s.replace(c + "", "");
            int n = s.length() - s1.length();
            System.out.println(c + "=" + n);
            s = s1;
        }
    }
}
