
import java.util.*;
public class SelectionSort {
    public static void main(String[] args) {
        int[] a = { 5, 4, 1, 3, 2 };
        for (int i = 0; i < a.length - 1; i++) {
            int minPos = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[minPos] > a[j]) {
                    minPos = j;
                }
            }
            int temp = a[i];
            a[i] = a[minPos];
            a[minPos] = temp;
        }
        System.out.println(Arrays.toString(a));
    }
}
