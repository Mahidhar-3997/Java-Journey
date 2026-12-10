public class SecondMax {
    public static void main(String[] args) {
        int[] a = { 2, 4, 68, 21, 67, 22, 56, 81 };

        int max1 = 0;
        int max2 = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max1) {
                max2 = max1;
                max1 = a[i];
            } else if (a[i] > max2 && a[i] != max1) {
                max2 = a[i];
            }
        }
        System.out.println("second max element is ="+max2);

    }
}