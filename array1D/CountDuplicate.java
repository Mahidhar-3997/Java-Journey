public class CountDuplicate {
    public static void main(String[] args) {
        int[] a = { 1, 2, 1, 3, 4, 2, 5, 1,3,5 };
        int dCount = 0;
        for (int i = 0; i < a.length; i++) {
            boolean visited = false;
            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    visited = true;
                    break;
                }
            }
            if (visited) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count > 1) {
                dCount++;
            }
        }
        System.out.println("duplicate elemnts count=" + dCount);
    }
}
