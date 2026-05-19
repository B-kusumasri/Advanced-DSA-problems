import java.util.*;
class Krushkal
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of vertices");
		int V=sc.nextInt();
		System.out.println("Enter no of edges");
		int M=sc.nextInt();
		int edges[][]=new int[M][3];
		System.out.println("Enter sr,sc,weight");
		for(int i=0;i<M;i++)
		{
			edges[i][0]=sc.nextInt();
			edges[i][1]=sc.nextInt();
			edges[i][2]=sc.nextInt();
		}
		int ans=findMST(V,edges);
		System.out.println("The MST cost is "+ans);
	}
	public static int findMST(int v,int[][] edges)
	{
		int par[]=new int[v+1];
		for(int i=0;i<v;i++)
		{
			par[i]=i;
		}
		Arrays.sort(edges,(x,y)->x[2]-y[2]);
		int cost=0;
		int count=0;
		for(int i=0;i<edges.length;i++)
		{
			int x=edges[i][0];
			int y=edges[i][1];
			int z=edges[i][2];
			if(find(par,x)!=find(par,y))
			{
				union(par,x,y);
				cost+=z;
				count++;
				if(count==v-1)
				break;
			}
		}
		return cost;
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