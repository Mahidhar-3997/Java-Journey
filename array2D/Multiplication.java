import java.util.Arrays;

public class Multiplication {
    public static void main(String[] args) {
        int[][] a = { { 4, 10, 9 }, { 12, 2, 7 }, { 5, 3, 16 } };
        int[][] b = { { 4, 3, 1 }, { 9, 6, 5 }, { 3, 2, 1 } };

        int[][] c = new int[a.length][a.length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[i].length; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        for (int i = 0; i < c.length; i++) {
            System.out.println(Arrays.toString(c[i]));
        }
    }
}
