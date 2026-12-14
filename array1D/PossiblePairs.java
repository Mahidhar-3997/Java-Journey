public class PossiblePairs {
    public static void main(String[] args) {
        int[] a = { 4, 2, 6, 2, 7, 9, 10 };
        pairs(a);
    }

    public static void pairs(int[] a) {
        int n = a.length ;
        int tp = (n * (n - 1)) / 2;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                System.out.print("(" + a[i] + "," + a[j] + ")");
            }
            System.out.println();

        }
        System.out.println(tp);
    }
}
