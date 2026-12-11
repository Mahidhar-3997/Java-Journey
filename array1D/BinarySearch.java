import java.util.*;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = { 1,2,3,4,5,6,7,8,9};

        System.out.println("Enter the key :");
        int key = sc.nextInt();
        int st = 0;
        int end = a.length - 1;
        boolean found = false;
        while (st <= end) {
            int mid = (st + end) / 2;
            if (a[mid] == key) {
                System.out.println("element present at :" + mid + "index");
                found = true;
                break;
            } else if (key < a[mid]) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        if (!found) {
            
            System.out.println("element is not present.");
        }
    }
}
