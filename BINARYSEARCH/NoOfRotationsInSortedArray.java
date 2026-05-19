import java.util.*;
class NoOfRotationsInSortedArray
{

public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n,x;
        n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("enter sorted  Array:");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        
	int res=noOfRotations(a,n);
	System.out.println("The no pf rotations are "+res);
     }
	public static int noOfRotations(int a[],int n)
	{
		int l=0,h=n-1;
		while(l<h)
		{
			int m=(l+h)/2;
			if(a[m]>a[h])
			l=m+1;
			else
			h=m;
		}
		return l;
	}
}
			