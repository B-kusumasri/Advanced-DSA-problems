//DP using tabulation
import java.util.*;
class ShortestCommonSuperSeqValue
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String s1,s2;
		int m=sc.nextInt();
		int n=sc.nextInt();;
		System.out.println("enter String1:");
		s1=sc.next();
		System.out.println("enter String2:");
		s2=sc.next();
		String res=lcs(s1,m,s2,n);
		System.out.println("The length of shortest common supersequence is "+res);
	}
	public static String lcs(String s1,int m,String s2,int n)
	{
		int[][] dp=new int[m+1][n+1];
		for(int i=0;i<m+1;i++)
			dp[i][0]=0;
		for(int j=0;j<n+1;j++)
			dp[0][j]=0;
		for(int i=1;i<m+1;i++)
		{
			for(int j=1;j<n+1;j++)
			{
				if(s1.charAt(i-1)==s2.charAt(j-1))
				dp[i][j]=dp[i-1][j-1]+1;
				else
				dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
			}
		}
		StringBuilder ans=new StringBuilder();
		int i=m,j=n;
		while(i>0 && j>0)
		{
			if(s1.charAt(i-1)==s2.charAt(j-1)){
				ans.append(s1.charAt(i-1));
				i--;
				j--;
			}
			else if(dp[i-1][j]>dp[i][j-1]){
				ans.append(s1.charAt(i-1));
				i--;
			}
			else{
				ans.append(s2.charAt(j-1));
				j--;
			}
		}
		while(i>0){
			ans.append(s1.charAt(i-1));
			i--;
		}
		while(j>0){
			ans.append(s2.charAt(j-1));
			j--;
		}
		return ans.reverse().toString();
	}
}
			