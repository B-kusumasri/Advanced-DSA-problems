import java.util.*;
class TernarySearch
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
        System.out.println("enter x:");
        x=sc.nextInt();
	int res=ternarySearch(a,n,x);
	System.out.println("The element found at "+res);
     }
     public static int ternarySearch(int a[],int n,int x)
     {
	int l=0,h=n-1;

	while(l<=h)
	{
		int m1=l+(h-l)/3;
		int m2=h-(h-l)/3;
		if(x==a[m1])
		return m1;
		else if(x==a[m2])
		return m2;
		else if(x<a[m1])
		h=m1-1;
		else if(x>a[m2])
		l=m2+1;
		else
		{
			l=m1+1;
			h=m2-1;
		}
	}
	return -1;
    }
}