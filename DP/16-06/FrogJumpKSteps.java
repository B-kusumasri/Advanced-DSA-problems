import java.util.*;
class FrogJumpKSteps
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=sc.nextInt();
		int h[]=new int[n];	
		for(int i=0;i<n;i++)
		{
			h[i]=sc.nextInt();
		}
		int res=minCost(h,n,k);
		System.out.println(res);
	}
	public static int minCost(int h[],int n,int k)
	{
		int dp[]=new int[n];
		dp[0]=0;
		dp[1]=Math.abs(h[1]-h[0]);
		for(int i=2;i<n;i++)
		{
			int m1=Integer.MAX_VALUE;
			for(int j=1;j<=k;j++)
			{
				if(i-j>=0)
				{
					int c=Math.abs(h[i]-h[i-j])+dp[i-j];
					m1=Math.min(m1,c);
				}
			}
			dp[i]=m1;
		}
		return dp[n-1];
	}
}