public class MaxElement {
    public static void main(String[] args) {
        int[] a = { 2, 6, 9, 3, 5, 7, 2, 8 };
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println("max element =" + max);
    }
}
