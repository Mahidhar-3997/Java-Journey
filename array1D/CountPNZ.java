public class CountPNZ {
    public static void main(String[] args) {
        int[] a = { -1, -4, -9, 0, 5, 3, 7, 2, 0, 10, 0 };

        int pCount = 0;
        int nCount = 0;
        int zero = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) {
                pCount++;
            } else if (a[i] < 0) {
                nCount++;
            } else {
                zero++;
            }
        }
        System.out.println(pCount);
        System.out.println(nCount);
        System.out.println(zero);
    }
}
