import java.util.Arrays;

public class SumOfTwoUnequal {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 4, 5, 6, 7 };
        int[] b = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int l = a.length < b.length ? a.length : b.length;
        for (int i = 0; i < l; i++) {
            if ( a.length > b.length) {
                a[i] += b[i];
            } else {
                b[i] += a[i];
            }
        }
        a = a.length > b.length ? a : b;
        System.out.println(Arrays.toString(a));
    }
}
