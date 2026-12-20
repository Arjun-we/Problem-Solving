import java.util.*;
class Codechef
{
	 public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- >0){
		    int n = sc.nextInt();
    		int[] arr = new int[n];
    		int max = Integer.MIN_VALUE;
    		for(int i=0;i<n;i++){
    		    arr[i] = sc.nextInt();
    		    if(max<arr[i]){
    		        max = arr[i];
    		    }
    		}
    		System.out.println(max);
		}
		sc.close();
	}
}