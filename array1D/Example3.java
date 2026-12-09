import java.util.*;

public class Example3 {
    public static void main(String[] args) {
        System.out.println("taking elements from user");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j]+" ");
        }
        System.out.println(arr.length);
        System.out.println(Arrays.toString(arr));
    }
}
