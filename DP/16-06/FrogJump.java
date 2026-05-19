import java.util.*;
class FrogJump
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
		int res=minCost(h,n);
		System.out.println(res);
	}
	public static int minCost(int h[],int n)
	{
		int dp[]=new int[n];
		dp[0]=0;
		dp[1]=Math.abs(h[1]-h[0]);
		for(int i=2;i<n;i++)
		{
			int d1=Math.abs(h[i]-h[i-2]);
			int d2=Math.abs(h[i]-h[i-1]);
			dp[i]=dp[i]+Math.min(d1+dp[i-2],d2+dp[i-1]);
		}
		return dp[n-1];
	}
}