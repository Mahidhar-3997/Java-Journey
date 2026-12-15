public class MaxSubKadans {

    public static void main(String[] args) {
        int[] a = { -2, -3, 4, -1, -2, 1, 5, -3 };
        kadans(a);
    }

    public static void kadans(int[] a) {
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            cs = java.lang.Math.max(a[i], cs + a[i]);
            if (cs < 0) {
                cs = 0;
            }
            ms = java.lang.Math.max(cs, ms);
        }
        System.out.println("max sub array sum is :" + ms);
    }
}