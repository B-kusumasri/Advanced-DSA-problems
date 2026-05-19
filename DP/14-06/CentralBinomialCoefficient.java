import java.util.*;
class CentralBinomialCoefficient
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n:");
		int n=sc.nextInt();
		int res=findNCK(n);
		System.out.println("The central binomial coefficient is "+res);
	}
	public static int findNCK(int n)
	{
		int dp[][]=new int[2*n+1][n+1];
		for(int i=0;i<=2*n;i++)
		dp[i][0]=1;
		for(int i=1;i<=n;i++)
		dp[i][i]=1;
		for(int i=2;i<=2*n;i++)
		{
			for(int j=1;j<=Math.min(i,n);j++)
			{
				dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
			}
		}
		return dp[2*n][n];
	}
}