public class PairOfSum {
    public static void main(String[] args) {
        int[] a = { 2, 3, 5, 1, 6, 2, 7, 2, 1, 4, 5, 2, 3, 1 };
        int sum = 5;
        for (int i = 0; i < a.length; i++) {
            for (int j = i+1; j < a.length; j++) {
                if (a[i] + a[j] == sum) {
                    System.out.print("(" + a[i] + "," + a[j] + ")");
                }
            }
            System.out.println();
        }
    }
}
