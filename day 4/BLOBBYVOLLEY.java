import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            int alice = 0;
            int bob = 0;
            char server = 'A';
            for (int i = 0; i < n; i++) {
                char winner = s.charAt(i);
                if (server == winner) {
                    if (winner == 'A') {
                        alice++;
                    } else {
                        bob++;
                    }
                } else {
                    server = winner;

                }
            }
            System.out.println(alice + " " + bob);
        }
        scanner.close();
    }
}
