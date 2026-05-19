import java.util.*;
class MinFallingPathSumTriangle
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m[][]=new int[n][n];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				m[i][j]=sc.nextInt();
			}
		}
		System.out.println(minPathSum(m,n));
	}
		
	public static int minPathSum(int[][] m,int n)
		{
			int[][] dp=new int[n][n];
			for(int i=0;i<n;i++)
			dp[n-1][i]=m[n-1][i];
			for(int i=n-2;i>=0;i--)
			{
				for(int j=0;j<=i;j++)
				{
					dp[i][j]=m[i][j]+Math.min(dp[i+1][j],dp[i+1][j+1]);
				}
			}
			return dp[0][0];
		}
	
}
			
				

				