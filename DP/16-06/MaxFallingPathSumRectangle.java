import java.util.*;
class MaxFallingPathSumRectangle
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
			dp[0][i]=m[0][i];
			for(int i=1;i<n;i++)
			{
				for(int j=0;j<n;j++)
				{
					int maxLeftDiagonal = Integer.MIN_VALUE;
        				int maxRightDiagonal = Integer.MIN_VALUE;
					if (j > 0)
            				maxLeftDiagonal = dp[i - 1][j - 1]; 
        				if (j < n - 1)
            				maxRightDiagonal = dp[i - 1][j + 1];
					dp[i][j]=m[i][j]+Math.max(dp[i-1][j],Math.max(maxLeftDiagonal,maxRightDiagonal));
				}
			}
			int max=Integer.MIN_VALUE;
			for(int i=0;i<n;i++)
			{
				if(dp[n-1][i]>max)
				max=dp[n-1][i];
			}
			return max;
		}
	
}
			
				

				