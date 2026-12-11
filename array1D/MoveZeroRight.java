import java.util.Arrays;

public class MoveZeroRight {
    public static void main(String[] args) {
        int[] a = { 0, 1, 0, 3, 12, 0, 5 };
        int j = a.length - 1;

        for (int i = 0; i < j; i++) {
            if (a[i] == 0) {
                int temp = a[i];
                for (int k = i; k < j; k++) {
                    
                    a[k] = a[k+ 1];
                }
                a[j] = temp;
    
                j--;
                i--;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
