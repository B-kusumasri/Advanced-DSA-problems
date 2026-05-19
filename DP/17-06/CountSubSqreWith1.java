import java.util.*;
class CountSubSqreWith1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		int a[][]=new int[n][m];
		System.out.println("Enter matrix which contains all 0's and 1's");
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		int res=countOfSubSqre(a,n,m);
		System.out.println("The no of sub square matrix with 1's is "+res);
	}
	public static int countOfSubSqre(int[][] a,int n,int m)
		{
			int ans=0;
			int dp[][]=new int[n][m];
			for(int i=0;i<n;i++)
			{
				dp[i][0]=a[i][0];
				ans+=dp[i][0];
			}
			for(int j=1;j<m;j++)
			{		
				dp[0][j]=a[0][j];
				ans+=dp[0][j];
			}
			for(int i=1;i<n;i++)
			{
				for(int j=1;j<m;j++)
				{
					if(a[i][j]==1)
					dp[i][j]=1+Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i][j-1]));
					ans+=dp[i][j];
				}
			}
			return ans;
		}
}
	
		