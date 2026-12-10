public class ElementFrequecy1 {
    public static void main(String[] args) {
        int[] a = { 1, 3, 2, -1, 0, 3, 2, 4, 1, -2, 0, 4, 5 };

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
            System.out.println(a[i] + "=" + count);
        }
    }
}
