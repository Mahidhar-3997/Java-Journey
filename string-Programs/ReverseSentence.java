import java.util.*;
public class ReverseSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.nextLine();
        int i = s.length() - 1;
        int j = s.length() - 1;
        String res = "";
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            int k = i + 1;
            while (k <= j) {
                res += s.charAt(k);
                k++;
            }
            if (i >= 0) {
                res += " ";
            }
            j = i;
            i--;
        }
        System.out.println(res);
        System.out.println("-----------------");
        String s1 = sc.nextLine();
        reverse(s1);
    }

    public static void reverse(String s) {
        String[] a = s.split(" ");
        String res = "";
        for (int i = a.length - 1; i >= 0; i--) {
            res += a[i]+" ";
        }
        System.out.println(res.trim());
    }
}
