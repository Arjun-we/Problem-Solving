import java.util.*;
class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int last = n % 10;
            while (n >= 10) {
                n = n / 10;
            }
            int first = n;
            System.out.println(first + last);
        }
        sc.close();
    }
}