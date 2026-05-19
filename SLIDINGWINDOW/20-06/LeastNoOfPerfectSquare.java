import java.util.*;
class LeastNoOfPerfectSquare
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n");
		int n=sc.nextInt();
		int res=countSquares(n);
		System.out.println("The Least no of perfect squares that sum to n is "+res);
	}
	public static int countSquares(int n)
	{
		int dp[]=new int[n+1];
		dp[0]=0;
		for(int i=1;i<=n;i++)
		{
			while(i*i<=n)
			{
				