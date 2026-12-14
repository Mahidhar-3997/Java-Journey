public class ContinuousSubArray {
    public static void main(String[] args) {
        int[] a = { 2, 4, 6, 8, 10 };
        sub(a);
    }

    public static void sub(int[] a) {
        int n = a.length;
        int tp = (n * (n + 1)) / 2;
        for (int i = 0; i < a.length; i++) {
            for (int j = i; j < a.length; j++) {

                for (int k = i; k <= j; k++) {
                    System.out.print(a[k] + " ");
                    
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("total sub arrays=" + tp);
    }
}
