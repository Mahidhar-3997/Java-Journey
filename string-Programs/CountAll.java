import java.util.Scanner;
public class CountAll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        int uCount = 0;
        int lCount=0;
        int num = 0;
        int special = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                uCount++;
            } else if (c >= 'a' && c <= 'z') {
                lCount++;
            } else if (c >= '1' && c <= 9) {
                num++;
            } else {
                special++;
            }
        }
        System.out.println("upper count: " + uCount);
        System.out.println("lower count: " + lCount);
        System.out.println("number count: " + num);
        System.out.println("special count: " + special);
    }
}
