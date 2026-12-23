import java.util.*;
class Codechef {
    
    static HashMap<Long, Long> map = new HashMap<>();
    static long solve(long n) {
        if (n == 0)
            return 0;

        if (map.containsKey(n))
            return map.get(n);

        long ans = Math.max(n, solve(n/2) + solve(n/3) + solve(n/4));
        map.put(n, ans);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLong()) {
            long n = sc.nextLong();
            System.out.println(solve(n));
        }
    }
}

