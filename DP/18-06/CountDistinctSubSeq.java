import java.util.*;
class CountDistinctSubSeq
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		System.out.println("enter Strings that s1 is bigger than s2:");
		String s1=sc.next();
		String s2=sc.next();
		int res=countOfDistSubSeq(s1,s2,n,m);
		System.out.println("the count is "+res);
	}
	public static int countOfDistSubSeq(String s1,String s2,int n,int m)
	{
		int dp[][]=new int[m+1][n+1];
		for(int i=0;i<=n;i++)
		dp[0][i]=1;
		for(int i=1;i<=m;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(s2.charAt(i-1)==s1.charAt(j-1))
				dp[i][j]=dp[i][j-1]+dp[i-1][j-1];
				else
				dp[i][j]=dp[i][j-1];
			}
		}
		return dp[m][n];
	}
}