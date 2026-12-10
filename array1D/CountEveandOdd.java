public class CountEveandOdd {
    public static void main(String[] args) {
        
        int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int eCount = 0;
        int oCount = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                eCount++;
            } else {
                oCount++;
            }
        }
        System.out.println("even count=" + eCount);
        System.out.println("odd count=" + oCount);
    }
}
