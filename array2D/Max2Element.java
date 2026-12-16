public class Max2Element {
    public static void main(String[] args) {
        int[][] a = { { 4, 10, 9 }, { 12, 2, 7 }, { 5, 3, 16 } };
        int max1 = 0;
        int max2 = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] > max1) {
                    max2 = max1;
                    max1 = a[i][j];
                } else if (a[i][j] > max2 && a[i][j] != max1) {
                    max2 = a[i][j];
                }
            }
        }
        System.out.println("secon max element is: "+max2);
    }
}
