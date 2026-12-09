import java.util.*;
public class MinElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = { 9, 2, 6, 1, 7, 5 };
        int min = a.length - 1;

        for (int i = 0; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }
        System.out.println("smallest element is =" + min);
    }
}
