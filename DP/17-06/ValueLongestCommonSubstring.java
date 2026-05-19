import java.util.*;
class ValueLongestCommonSubstring
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String s1=sc.next();
		String s2=sc.next();
		String res=lcSubString(s1,s2);
		System.out.println("The longest common substring is "+res);
	}
	public static String lcSubString(String s1,String s2)
	{
		int m=s1.length();
		int n=s2.length();
		int dp[][]=new int[m+1][n+1];
		int ans=0;
		int start=0,end=-1;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=m;j++)
			{
				if(s1.charAt(i-1)==s2.charAt(j-1))
				{
					dp[i][j]=dp[i-1][j-1]+1;
					ans=Math.max(ans,dp[i][j]);
					start=i;
					end=j;
				}
			}
		}
		System.out.println("the length is "+ans);
		StringBuilder sb=new StringBuilder();
		while(dp[start][end]!=0)
		{
			sb.append(s1.charAt(start-1));
			start--;
			end--;
		}
		return sb.reverse().toString();
	}
}

	