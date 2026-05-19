import java.util.*;
class FirstLastOccurance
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
	int r1=firstOccur(a,n,x);
	int r2=lastOccur(a,n,x);
	System.out.print(r1+" "+r2);
        
    }
    public static int firstOccur(int a[],int n,int x)
    {
	int l=0,h=n-1;
	while(l<=h)
	{
		int m=(l+h)/2;
		if(l==m && a[m]==x)
		return l;
		else if(x==a[m]  && x>a[m-1])
		return m;
		else if(x>a[m])
		l=m+1;
		else
		h=m-1;
		
	}
	return -1;	
    }
     public static int lastOccur(int a[],int n,int x)
    {
	int l=0,h=n-1,res=-1;
	while(l<=h)
	{
		int m=(l+h)/2;
		if(h==m && a[m]==x)
		return h;
		else if(x==a[m] && x<a[m+1])
		return m;
		else if(x<a[m])
		h=m-1;
		else
		l=m+1;
	}
	return -1;
     }
}
    
		