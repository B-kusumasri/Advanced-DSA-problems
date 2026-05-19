import java.util.*;
class BuySellMaxProfit
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		a[i]=sc.nextInt();
		int res=maxProfit(a,n);
		System.out.println("The maximim profit is "+res);
	}
	public static int maxProfit(int[] a,int n)
	{
		int min=a[0];
		int max=a[0];
		int res=0;
		int i=0;
		while(i<n)
		{
			if(a[i]>a[i+1])
			i++;
			else
			min=a[i];
		}
		while(i<n)
		{
			if(a[i]<a[i+1])
			i++;
			else
			max=a[i];
			res+=max-min;
		}
		return res;
	}
}