public class SecondMin {
    public static void main(String[] args) {
        int[] a = { 34, 52, 57, 28, 14, 873, 612, 62, 45 };
        int min1 = a[0];
        int min2 = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < min1) {
                min2 = min1;
                min1 = a[i];
            } else if (a[i] < min2 && a[i] != min1) {
                min2 = a[i];
            }
        }
        System.out.println("second min = " + min2);
    }
}
