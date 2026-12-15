
public class MaxElement {
    public static void main(String[] args) {
        int[][] a = { { 4, 3, 1 }, { 9, 6, 5 }, { 3, 2, 1 } };
        int max = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                }
            }
        }
        System.out.println("max element is :" + max);
    }
}
