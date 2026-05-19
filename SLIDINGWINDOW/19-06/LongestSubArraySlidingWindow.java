import java.util.*;
class LongestSubArraySlidingWindow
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
		int s=0;
		HashMap<Integer,Integer> hm=new HashMap<>();
		for(int i=0;i<n;i++)
		{
			if(a[i]==0)
			s=s-1;
			else
			s=s+1;
			if(s==0)
			res=Math.max(res,i+1);
			if(hm.containsKey(s))
			res=Math.max(res,i-hm.get(s));
			else
			hm.put(s,i);
		}
		return res;
	}
}