import java.util.*;
class CountPathsBFS{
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
		int ans=bfs(src,dest,adj);
		return ans;
	}
	public static int bfs(int src,int dest,ArrayList<ArrayList<Integer>> adj)
	{ 
		Queue<Integer> q=new LinkedList<>();
		int c=0;
		q.add(src);
		while(!q.isEmpty())
		{
			int x=q.poll();
			if(x==dest)
			c++;
			for(int y:adj.get(x))
			{
				q.add(y);
			}
		}
		return c;
	}
}
		
