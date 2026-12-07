import java.util.*;
public class RepeatedOccurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s1 = sc.next();
        String s2="";
        char[] a = s1.toCharArray();
        int count=0;
        int i=0;
        char c;
        while (i < a.length) {
            c =a[i];
            count = 1;
            i++;
            while (i < a.length && c == a[i]) {
                count++;
                i++;
            }
            s2 += count+""+ c;
        }
        System.out.println(s2);
    }
}
