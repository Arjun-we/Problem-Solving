
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int largest = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();

                if (x > largest) {
                    second = largest;
                    largest = x;
                }
                else if (x > second && x != largest) {
                    second = x;
                }
            }

            System.out.println(largest + second);
        }

        sc.close();
    }
}
