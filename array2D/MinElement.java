public class MinElement {
    public static void main(String[] args) {
        int[][] a = { { 4, 3, 1 }, { 9, 6, 5 }, { 12, 4, 10 } };
        int min = a[0][0];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                }
            }
        }
        System.out.println("min element is:" + min);
    }
}
