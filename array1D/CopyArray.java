import java.util.Arrays;

public class CopyArray {
    public static void main(String[] args) {
        int[] a = { 9, 8, 7, 6, 5, 4 };
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i];
        }
        System.out.println(Arrays.toString(b));
    }
}
