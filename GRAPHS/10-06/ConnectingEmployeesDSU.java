import java.util.*;
class ConnectingEmployeesDSU
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int N=sc.nextInt();
		int Q=sc.nextInt();
		sc.nextLine();
		int par[]=new int[N+1];
		int s[]=new int[N+1];
		for(int i=0;i<=N;i++)
		{
			par[i]=i;
			s[i]=1;
		}
		for(int i=0;i<Q;i++)
		{
			String ch[]=sc.nextLine().split(" ");
			if(ch[0].equals("Q"))
			{
				int ans=getTotal(par,s,Integer.parseInt(ch[1]));
				System.out.println("The size of the company is "+ans);
			}
			else
			{
				int a=Integer.parseInt(ch[1]);
				int b=Integer.parseInt(ch[2]);
				union(par,s,a,b);
			}
		}
	}
	public static int find(int par[],int x)
	{
		if(par[x]==x)
		return x;
		return find(par,par[x]);
	}
	public static void union(int par[],int s[],int x,int y)
	{
		int x1=par[x];
		int y1=par[y];
		if(x1!=y1)
		{
			par[y1]=x1;
			s[x1]=s[x1]+s[y1];
		}
	}
	public static int getTotal(int par[],int s[],int x)
	{
		return s[find(par,x)];
	}
}

		