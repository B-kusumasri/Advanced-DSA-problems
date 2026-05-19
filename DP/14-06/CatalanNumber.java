import java.util.*;
class CatalanNumber
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int res=findCatalan(n);
		System.out.println("The nth catalan number is "+res);
	}
	public static int findCatalan(int n)
	{
		if(n==0 || n==1)
		return 1;
		int dp[]=new int[n+1];
		dp[0]=1;
		dp[1]=1;
		for(int i=2;i<=n;i++)	
		{
			for(int j=0;j<i;j++)
			{
				dp[i]=dp[i]+dp[j]*dp[i-j-1];
			}
		}
		return dp[n];
	}
}