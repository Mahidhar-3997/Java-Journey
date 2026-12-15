import java.util.*;

public class JaggedArray {
    public static void main(String[] args) {

        int[][] a = { { 1, 2, 3, 4 }, { 5, 6 }, { 7, 8, 9, 10, 12 } };
        for (int i = 0; i < a.length; i++) {
            System.out.println(Arrays.toString(a[i]));
        }
    }
}
