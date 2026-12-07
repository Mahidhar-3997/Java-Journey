import java.util.*;
public class LargesString {
    public static void main(String[] args) {
        System.out.println("string array:");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String[] a = new String[size];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.next();
        }
        System.out.println(Arrays.toString(a));
        String largest = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i].length() > largest.length()) {
                largest = a[i];
            }
        }
        System.out.println(largest);
    }
}
