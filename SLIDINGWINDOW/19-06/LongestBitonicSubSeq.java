import java.util.*;
class LongestBitonicSubSeq
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter array elements");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int res=maxLength(a,n);
		System.out.println("The longest bitonic subsequence is "+res);
	}
	public static int maxLength(int a[],int n)
	{
		int lis[]=new int[n];
		int lds[]=new int[n];
		for(int i=0;i<n;i++)
		{
			lis[i]=1;
			lds[i]=1;
		}
		for(int i=1;i<n;i++)
		{
			for(int j=0;j<i;j++)
			{
				if(a[i]>a[j])
				{
					if(lis[j]+1 > lis[i])
					lis[i]=1+lis[j];
				}
			}
		}
		for(int i=n-2;i>=0;i--)
		{
			for(int j=n-1;j>i;j--)
			{
				if(a[i]>a[j])
				{
					if(lds[j]+1 > lds[i])
					lds[i]=1+lds[j];
				}
			}
		}
		int res=0;
		for(int i=0;i<n;i++)
		{
			if(lis[i]>1 && lds[i]>1)
			res=Math.max(res,lis[i]+lds[i]-1);
		}
		return res;
	}
}