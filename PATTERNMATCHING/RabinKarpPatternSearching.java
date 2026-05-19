import java.util.*;
class RabinKarpPatternSearching
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter large text");
		String s=sc.nextLine();
		System.out.println("enter pattern:");
		String pat=sc.nextLine();
		int d=256;
		int q=101;
		searchRobinKarp(s,pat,d,q);
	}
	public static void searchRobinKarp(String s,String pat,int d,int q)
	{
		int n=s.length();
		int m=pat.length();
		int h=1,p=0,t=0;
		for(int i=0;i<m-1;i++)
		{
			h=(h*d)%q;
		}
		for(int i=0;i<m;i++)
		{
			p=(d*p+(int)pat.charAt(i))%q;
			t=(d*t+(int)s.charAt(i))%q;
		}
		int j;
		System.out.println("Pattern found at ");
		for(int i=0;i<=n-m;i++)
		{
			if(p==t)
			{
				for(j=0;j<m;j++)
				{
					if(pat.charAt(j)!=s.charAt(i+j))
					break;
				}
				if(j==m)
				System.out.print(i+" ");
			}
			if(i<n-m)
			{
				t=(d* ((int)t-s.charAt(i)*h )+ (int)s.charAt(i+m))%q;
				if(t<0)
				t=t+q;	
			}
		}
	}
}
				
		