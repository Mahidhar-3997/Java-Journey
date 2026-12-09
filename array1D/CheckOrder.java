import java.util.*;
public class CheckOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        boolean flag = true;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                flag = false;
            }
        }
        if (flag) {
            System.out.println("Array is sorted");
        } else {
            System.out.println("arrayis not sorted");
        }
    }
}
