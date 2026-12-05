import java.util.*;

public class IsoGram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.next();
        boolean isogram = true;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    isogram = false;
                    break;
                }
            }
            if (!isogram) {
                break;
            }
        }
        if (isogram) {
            System.out.println("Isogram");
        } else {
            System.out.println("Not Isogram");
        }
    }
}
// isogram means word a distinct character.
