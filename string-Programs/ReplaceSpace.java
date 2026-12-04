import java.util.*;

public class ReplaceSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String s = sc.nextLine();
        char[] a = s.toCharArray();
        for (int i = 0; i < a.length; i++) {
            if (a[i] == 'a' || a[i] == 'e' || a[i] == 'i' || a[i] == 'o' || a[i] == 'u') {
                a[i] = ' ';
            }
        }
        for (int j = 0; j < a.length; j++) {
            System.out.print(a[j]);
        }
        System.out.println();
        String s2 = "ArithmeticOperation";
        m1(s2);
    }

    public static void m1(String s) {
        s = s.replaceAll("[aeiouAEIOU]", " ");
        System.out.println(s);
    }
}
