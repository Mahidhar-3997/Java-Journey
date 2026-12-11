public class MaxMinDiff {
    public static void main(String[] args) {
        int[] a = { 10, 5, 30, 2, 15, 8 };
        int max = 0;
        int min = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }
        int diff = max - min;
        System.out.println(diff);

    }
}
