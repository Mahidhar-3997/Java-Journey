import java.util.*;
public class LargestLexicographically {
    public static void main(String[] args) {
        System.out.println("Enter the string array:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.next();
        }
        String largest = a[0];
        for (int j = 1; j < a.length; j++) {
            if (largest.compareTo(a[j]) < 0) {
                largest = a[j];
            }
        }
        System.out.println(largest);
    }
}
