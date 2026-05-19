import java.util.*;
class LongestSubArrayWithEqual01Counter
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
		System.out.println("The longest subarray with equal 0's&1's is "+res);
	}
	public static int maxLength(int a[],int n)
	{
		int res=0;
		for(int i=0;i<n;i++)
		{
			int zero=0,one=0;
			for(int j=i;j<n;j++)
			{
				if(a[j]==0)
				zero++;
				else
				one=one+1;
				if(zero==one)
				res=Math.max(res,j-i+1);
			}
		}
		return res;
	}
}