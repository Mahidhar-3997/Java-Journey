import java.util.*;
public class Permutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();
        permutate("", s);
    }

    public static void permutate(String res, String remaining) {
        if (remaining.length() == 0) {
            System.out.println(res);
            return;
        }
        for (int i = 0; i < remaining.length(); i++) {
            char c = remaining.charAt(i);
            String newRes = res + c;
            String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
            permutate(newRes, newRemaining);
        }
    }
}
