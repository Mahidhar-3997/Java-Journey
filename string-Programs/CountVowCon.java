import java.util.Scanner;
public class CountVowCon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String s = sc.next();
        int vCount = 0;
        int cCount = 0;
        for (int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vCount++;
            } else {
                cCount++;
            }
        }
        System.out.println("vowels count= " + vCount);
        System.out.println("consonents count= " + cCount);
    }
}
