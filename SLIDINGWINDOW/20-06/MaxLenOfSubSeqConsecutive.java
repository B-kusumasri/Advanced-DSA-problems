import java.util.*;
class MaxLenOfSubSeqConsecutive
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int h[]=new int[n];	
		for(int i=0;i<n;i++)
		{
			h[i]=sc.nextInt();
		}
		int res=maxLenSubSeq(h,n);
		System.out.println(res);
	}
	public static int maxLenSubSeq(int a[],int n)
	{
		int c=1;
		int res=Integer.MIN_VALUE;
		Arrays.sort(a);
		int i=1;
		while(i<n)
		{
			if(a[i-1]+1==a[i])
			{
				c++;
				i++;
			}
			else
			{
				res=Math.max(res,c);
				c=1;
				i++;
			}
		}
		res=Math.max(res,c);
		return res;
	}
}