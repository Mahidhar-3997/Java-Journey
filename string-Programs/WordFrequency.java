import java.util.Scanner;
public class WordFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string :");
        String s = sc.nextLine();
        String[] a = s.split(" ");

        for (int i = 0; i < a.length; i++) {
            
            if (a[i].equals("")) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i].equals(a[j])) {
                    count++;
                    a[j] = "";
                }
            }
            System.out.println(a[i] + "=" + count);
        }

    }
}
