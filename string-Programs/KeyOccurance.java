import java.util.Scanner;
public class KeyOccurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        char key = sc.next().charAt(0);
        int count = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            char c = s.charAt(i);
            if (c == key) {
                count++;
            }
        }
        System.out.println(key + "occurance is:" + count);
    }
}
