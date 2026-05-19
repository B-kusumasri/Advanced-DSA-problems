import java.util.*;
class CountPaths{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int V=sc.nextInt();
		int n=sc.nextInt();
		int[][] edges=new int[n][2];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<2;j++)
			{
				edges[i][j]=sc.nextInt();
			}
		}
		int src=sc.nextInt();
		int dest=sc.nextInt();
		int res=countPaths(V,edges,src,dest);
		System.out.println("The distinct paths in DAG "+res);
	}
	
	public static int countPaths(int V,int[][] edges,int src,int dest)
	{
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
		int ans=dfs(src,dest,adj);
		return ans;
	}
	public static int dfs(int src,int dest,ArrayList<ArrayList<Integer>> adj)
	{
		if(src==dest)
			return 1;
		int c=0;
		for(int x:adj.get(src))
		{
			c+=dfs(x,dest,adj);
		}
		return c;
	}
}
		
