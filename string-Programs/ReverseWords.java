import java.util.Scanner;
public class ReverseWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.nextLine();
        int i = 0;
        int j = 0;
        String res = "";
        while (j < s.length()) {
            while (j < s.length() && s.charAt(j) != ' ') {
                j++;
            }
            int k = j - 1;
            while (k >= i) {
                res += s.charAt(k);
                k--;
            }
            if (j < s.length()) {
                res += " ";
            }
            i = j;
            j++;
        }
        System.out.println(res);
        System.out.println("---------------------");
        String s2 = sc.nextLine();
        reverse(s2);
    }

    public static void reverse(String s) {
        String res = "";
        String[] a = s.split(" ");
        for (int i = 0; i < a.length; i++) {

            String word = a[i];
            for (int j = word.length()-1; j >= 0; j--) {
                res += word.charAt(j);
            }
            res += " ";
        }
        System.out.println(res.trim());
    }
}
