import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }
            int omStreak = 0;
            int addyStreak = 0;
            int maxOm = 0;
            int maxAddy = 0;
            for (int i = 0; i < n; i++) {
                if (a[i] > 0) {
                    omStreak++;
                } else {
                    omStreak = 0;
                }
                if (b[i] > 0) {
                    addyStreak++;
                } else {
                    addyStreak = 0;
                }
                maxOm = Math.max(maxOm, omStreak);
                maxAddy = Math.max(maxAddy, addyStreak);
            }
            if (maxOm > maxAddy) {
                System.out.println("OM");
            }
            else if (maxAddy > maxOm) {
                System.out.println("ADDY");
            }
            else {
                System.out.println("DRAW");
            }
        }
        scanner.close();
    }
}