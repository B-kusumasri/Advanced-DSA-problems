import java.util.*;
class MaximumMEXSlidingWindow
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter array elements");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int res=maxMEX(a,n,k);
		System.out.println("The maximum MEX is "+res);
	}
	public static int maxMEX(int a[],int n,int k)
	{
		TreeSet<Integer> ts=new TreeSet<>();
		for(int i=1;i<=n+1;i++)
		{
			ts.add(i);
		}
		int max=1;
		int ans=Integer.MIN_VALUE;
		int i=0,j=0;
		while(j<n)
		{
			if(ts.contains(a[j]))
			ts.remove(a[j]);
			int ws=j-i+1;
			if(ws<k)
			j++;
			else if(ws==k)
			{
				max=ts.first();
				ans=Math.max(ans,max);
				ts.add(a[i]);
				i++;
				j++;
			}
		}
		return ans;
	}
}
		