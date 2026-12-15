import java.util.*;
public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = { 1, 2, 3, 4, 5 };
        int[] b = new int[a.length];
        System.out.println("Enter the number of rotations:");
        int n = sc.nextInt();
        n = n % a.length;
        int j = 0;
        for (int i = a.length - n; i < a.length; i++) {
            b[j] = a[i];
            j++;
        }
        for (int i = 0; i < a.length - n; i++) {
            b[j] = a[i];
            j++;
        }
        System.out.println(Arrays.toString(b));

    }
}
