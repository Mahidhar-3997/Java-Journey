public class TripletSum {
    public static void main(String[] args) {
        int[] a = { 2, 3, 5, 1, 6, 4, 7 };
        int sum = 10;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                for (int k = j + 1; k < a.length; k++) {
                    if (a[i] + a[j] + a[k] == sum) {
                        System.out.println("("+a[i]+","+a[j]+","+a[k]+")");
                    }
                }
            }
        }
    }
}
