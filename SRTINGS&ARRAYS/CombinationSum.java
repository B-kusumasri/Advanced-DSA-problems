import java.util.*;
class CombinationSum
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int t=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int res=countOfCombSum(a,n,t);
		System.out.print("The no of possible combinations that add upto target is "+res);
	}
	public static int countOfCombSum(int a[],int n,int t)
	{
		int dp[]=new int[t+1];
		dp[0]=1;
		for(int i=1;i<=t;i++)
		{
			for(int j=0;j<a.length;j++)
			{
				if(a[j]<=i)
				dp[i]=dp[i]+dp[i-a[j]];
			}
		}
		return dp[t];
	}
}
		