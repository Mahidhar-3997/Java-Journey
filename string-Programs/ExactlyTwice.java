import java.util.Scanner;
public class ExactlyTwice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();

        int cCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // int count = 0;
            boolean visit = false;
            for (int k = 0; k < i; k++) {
                if (s.charAt(k) == c) {
                    visit = true;
                    break;
                }
            }
            int count = 1;
            if(visit){
                continue;
            }
            for (int j = i+1; j < s.length(); j++) {
                if (s.charAt(j) == c) {
                    count++;
                }
            }
            if (count == 2) {
                cCount++;
            }
        }
        System.out.println("charcter exact;y twice= " + cCount);
    }
}
