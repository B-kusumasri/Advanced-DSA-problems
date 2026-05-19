import java.util.*;
class CountOfSubArraysLessThanK
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n");
		int n=sc.nextInt();
		System.out.println("enter k");
		int k=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int res=countSubArrays(a,n,k);
		System.out.println("The count of subarrays where product less than k:"+res);
	}
	public static int countSubArrays(int a[],int n,int k)
	{
		if(k<=1)
        return 0;
		int p=1;
		int c=0;
		int j=0;
		for(int i=0;i<n;i++)
		{
			p=p*a[i];
			while(p>=k)
			{
				p=p/a[j];
				j++;
			}
			c+=i-j+1;
		}
		return c;
	}
}
		