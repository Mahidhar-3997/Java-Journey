import java.util.Scanner;

public class AllCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        int uvCount = 0;
        int ucCount = 0;
        int lvCount = 0;
        int lcCount = 0;
        String s = sc.next();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                    uvCount++;
                } else {
                    ucCount++;
                }
            } else {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    lvCount++;
                } else {
                    lcCount++;
                }
            }
        }
        System.out.println("Uppercase vowel count= " + uvCount);
        System.out.println("Uppercase consonent count= " + ucCount);
        System.out.println("Lowercase vowel count= " + lvCount);
        System.out.println("Lowercase consonent count= " + lcCount);
    }
}