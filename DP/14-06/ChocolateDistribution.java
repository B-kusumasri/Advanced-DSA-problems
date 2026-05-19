import java.util.*;
class ChocolateDistribution
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int res=minDiff(a,n,m);
		System.out.println("The minimum difference  is "+res);
	}
	public static int minDiff(int[] a,int n,int m)
	{
		Arrays.sort(a);
		int min=a[m-1]-a[0];
		for(int i=1;i<=n-m;i++)
		{
			int diff=a[i+m-1]-a[i];
			if(diff<min)
			min=diff;
		}
		return min;
	}
}