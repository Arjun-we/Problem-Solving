import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++)
        {
            a[i] = sc.nextLong();
        }
        long total = 0;
        long prev = Long.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--)
        {
            long buy = Math.min(a[i], prev - 1);
            if (buy < 0)
            {
                buy = 0;
            }
            total += buy;
            prev = buy;
        }
        System.out.println(total);
        sc.close();
    }
}