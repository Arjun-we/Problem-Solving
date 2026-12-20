import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0)
        {
            int n = sc.nextInt();
            String s = sc.next();
            int count = 0;
            for (int i = 0; i < n - 1; i++)
            {
                if (s.charAt(i) == s.charAt(i + 1))
                {
                    count++;
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}