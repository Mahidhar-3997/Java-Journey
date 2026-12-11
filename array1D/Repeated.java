public class Repeated {
    public static void main(String[] args) {
        int[] a = { 1, 2, 1, 3, 4, 2, 5, 3 };
        for (int i = 0; i < a.length; i++) {
            boolean visit = false;
            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    visit = true;
                }
            }
            if (visit) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(a[i]);
            }
        }
    }
}
