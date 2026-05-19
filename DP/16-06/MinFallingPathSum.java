import java.util.*;
class MinFallingPathSum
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
					int minLeftDiagonal = Integer.MAX_VALUE;
        				int minRightDiagonal = Integer.MAX_VALUE;
					if (j > 0)
            				minLeftDiagonal = dp[i - 1][j - 1]; 
        				if (j < n - 1)
            				minRightDiagonal = dp[i - 1][j + 1];
					dp[i][j]=m[i][j]+Math.min(dp[i-1][j],Math.min(minLeftDiagonal,minRightDiagonal));
				}
			}
			int min=Integer.MAX_VALUE;
			for(int i=0;i<n;i++)
			{
				if(min>dp[n-1][i])
				min=dp[n-1][i];
			}
			return min;
		}
	
}
			
				

				