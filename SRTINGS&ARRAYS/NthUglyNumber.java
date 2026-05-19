import java.util.*;
class NthUglyNumber
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n:");
		int n=sc.nextInt();
		int res=uglyNum(n);
		System.out.println("The nth ugly number is "+res);
	}
	public static int uglyNum(int n)
	{
		int dp[]=new int[n];
		dp[0]=1;
		int i2=0,i3=0,i5=0;
		for(int i=1;i<n;i++)
		{
			int n2=2*dp[i2];
			int n3=3*dp[i3];
			int n5=5*dp[i5];
			dp[i]=dp[i]+Math.min(n2,Math.min(n3,n5));
			if(dp[i]==n2)
			i2++;
			if(dp[i]==n3)
			i3++;
			if(dp[i]==n5)
			i5++;
		}
		return dp[n-1];
	}
}