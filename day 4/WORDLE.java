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
            String s = sc.next();
            String guess = sc.next();
            String result = "";
            for (int i = 0; i < 5; i++)
            {
                if (s.charAt(i) == guess.charAt(i))
                {
                    result += "G";
                }
                else
                {
                    result += "B";
                }
            }
            System.out.println(result);
        }
        sc.close();
    }
}