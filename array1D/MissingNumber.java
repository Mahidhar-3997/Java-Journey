public class MissingNumber {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 5, 6, 8, 9 };
        int p = 1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == p) {
                p++;
            } else {
                System.out.println(p);
                i--;
                p++;
            }
        }
    }
}
