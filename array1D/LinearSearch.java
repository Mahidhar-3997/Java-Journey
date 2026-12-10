import java.util.*;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = { 35, 5, 25, 9, 24, 78, 31, 46 };
        System.out.println(Arrays.toString(a));
        System.out.println("enter the element to search");
        int n = sc.nextInt();
        for (int i = 0; i < a.length; i++) {
            if (a[i] == n) {
                System.out.println("element present at " + i + "th index");
            }
        }
    }
}
