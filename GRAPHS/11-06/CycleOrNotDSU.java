import java.util.*;
class CycleOrNotDSU
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of vertices");
		int V=sc.nextInt();
		System.out.println("Enter no of edges");
		int M=sc.nextInt();
		int edges[][]=new int[M][2];
		System.out.println("Enter sr,sc,weight");
		for(int i=0;i<M;i++)
		{
			edges[i][0]=sc.nextInt();
			edges[i][1]=sc.nextInt();
		}
		boolean ans=isCycle(V,edges);
		if(ans)
		System.out.println("The graph contains cycle");
		else
		System.out.println("The graph not contains cycle");
	}
	public static boolean isCycle(int v,int[][] edges)
	{
		int par[]=new int[v+1];
		for(int i=0;i<v;i++)
		{
			par[i]=i;
		}
		
		for(int i=0;i<edges.length;i++)
		{
			int x=find(par,edges[i][0]);
			int y=find(par,edges[i][1]);
			if(x==y)
			return true;
			union(par,x,y);
		}
		return false;
	}
	public static int find(int[] par,int i)
	{
		if(par[i]==i)
		return i;
		return find(par,par[i]);
	}
	public static void union(int[] par,int x,int y)
	{
		int x1=find(par,x);
		int y1=find(par,y);
		par[x1]=y1;
	}
}