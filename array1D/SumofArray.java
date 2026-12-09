import java.util.*;
public class SumofArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];

        }
        System.out.println("Sum is= " + sum);
        average(sum, arr);
    }

    public static void average(int sum, int[] a) {
        int average = sum / a.length;
        System.out.println("average is= "+average);
    }
}
