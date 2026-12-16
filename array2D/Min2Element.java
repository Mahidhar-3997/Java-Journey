public class Min2Element {
    public static void main(String[] args) {
        int[][] a = { { 4, 10, 9 }, { 12, 2, 7 }, { 5, 3, 16 } };
        int min1 = a[0][0];
        int min2 = a[0][0];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] < min1) {
                    min2 = min1;
                    min1 = a[i][j];
                } else if (a[i][j] < min2 && a[i][j] != min1) {

                    min2 = a[i][j];
                }
            }
        }
        System.out.println("secon minimum element is :" + min2);
    }
}
