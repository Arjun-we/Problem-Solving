import java.util.*;
class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int previous = 0;
            boolean sorted = true;
            for (int i = 0; i < n; i++) {
                int current = sc.nextInt();
                if (current < previous) {
                    sorted = false;
                }
                previous = current;
            }
            System.out.println(sorted ? "YES" : "NO");
        }
        sc.close();
    }
}