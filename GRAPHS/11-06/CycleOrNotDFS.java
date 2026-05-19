import java.util.*;
class CycleOrNotDFS  
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int V=sc.nextInt();
		int m=sc.nextInt();
		int edges[][]=new int[V+1][2];
		for(int i=0;i<m;i++)
		{
			edges[i][0]=sc.nextInt();
			edges[i][1]=sc.nextInt();
		}
		ArrayList<ArrayList<Integer>> adj=new ArrayList<ArrayList<Integer>>();
		for(int i=0;i<V;i++)
		{
			adj.add(new ArrayList<>());
		}
		for(int i=0;i<edges.length;i++)
		{
			int x=edges[i][0];
			int y=edges[i][1];
			adj.get(x).add(y);
		}
		boolean ans=isCycle(V,adj);
		if(ans)
		System.out.println("given graph contains cycle");	
		else
		System.out.println("given graph not contains cycle");	
	}
	public static boolean isCycle(int v,ArrayList<ArrayList<Integer>> adj)
	{
		boolean vis[]=new boolean[v+1];
		boolean recStack[]=new boolean[v+1];
		for(int i=0;i<v;i++)
		{
			if(!vis[i] && dfs(adj,i,vis,recStack))
			return true;
		}
		return false;
	}
	public static boolean dfs(ArrayList<ArrayList<Integer>> adj,int s,boolean vis[],boolean recStack[])
	{
		if(recStack[s]==true)
		return true;
		if(vis[s]==true)
		return false;
		vis[s]=true;
		recStack[s]=true;
		for(int x:adj.get(s))
		{
			if(dfs(adj,x,vis,recStack))
			return true;
		}
		recStack[s]=false;
		return false;
	}
}
		