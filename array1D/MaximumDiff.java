public class MaximumDiff {
    public static void main(String[] args) {
        int[] a = { 2, 3, 10, 6, 4, 8, 1 };
        int maxdiff = a[1] - a[0];
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                int diff = a[j] - a[i];
                if (diff>maxdiff) {
                    maxdiff = diff;
                }
            }
        }
        System.out.println("max difference is:"+maxdiff);
    }
}
