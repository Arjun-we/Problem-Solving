import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            int first=sc.nextInt(),second=sc.nextInt();
            if(first<second){
                System.out.println("FIRST");
            }
            else if(first==second){
                System.out.println("ANY");
            }
            else{
                System.out.println("SECOND");
            }
        }

	}
}
