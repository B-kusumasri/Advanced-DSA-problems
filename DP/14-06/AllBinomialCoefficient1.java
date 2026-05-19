import java.util.*;
class AllBinomialCoefficient1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n:");
		int n=sc.nextInt();
		System.out.println("enter k:");
		int k=sc.nextInt();		
		int res[][]=findNCK(n,k);
		for(int i=0;i<=n;i++)
		{
			for(int j=0;j<=k;j++)
			{
				System.out.print(res[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static int[][] findNCK(int n,int k)
	{
		int dp[][]=new int[n+1][k+1];
		for(int i=0;i<=n;i++)
		dp[i][0]=1;
		for(int i=1;i<=k;i++)
		dp[i][i]=1;
		for(int i=2;i<=n;i++)
		{
			for(int j=1;j<=Math.min(i,k);j++)
			{
				dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
			}
		}
		int res[][]=new int[n+1][k+1];
		for(int i=0;i<=n;i++)
		{
			for(int j=0;j<=k;j++)
			{
				res[i][j]=dp[i][j];
			}
		}
		return res;
	}
}