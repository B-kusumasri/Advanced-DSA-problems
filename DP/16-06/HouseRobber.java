import java.util.*;
class HouseRobber
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int h[]=new int[n];	
		for(int i=0;i<n;i++)
		{
			h[i]=sc.nextInt();
		}
		int res=maxSum(h,n);
		System.out.println(res);
	}
	public static int maxSum(int a[],int n)
	{
		int dp[]=new int[n];
		dp[0]=a[0];
		dp[1]=Math.max(a[0],a[1]);
		for(int i=2;i<n;i++)
		{
			dp[i]=Math.max(a[i]+dp[i-2],dp[i-1]);
		}
		return dp[n-1];
	}
}