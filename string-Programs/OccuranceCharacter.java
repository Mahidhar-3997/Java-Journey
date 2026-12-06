import java.util.*;

public class OccuranceCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        System.out.println("Enter the character:");
        char c = sc.next().charAt(0);
        String s1 = s.replace(c + "", "");
        int n = s.length() - s1.length();
        System.out.println("occurance is=" + n);
    }
}
