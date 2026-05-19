import java.util.*;
class TopoSortDFS
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int V=sc.nextInt();
		int edges[][]=new int[V][2];
		for(int i=0;i<V;i++)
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
		int res[]=new int[V];
		res=topoSort(V,adj);
		System.out.println("the topological order is");
		for(int i=0;i<V;i++)
		{
			System.out.print(res[i]+" ");
		}
	}
	public static int[] topoSort(int v,ArrayList<ArrayList<Integer>> adj)
	{
		boolean vis[]=new boolean[v];
		Stack<Integer> st=new Stack<>();
		for(int i=0;i<v;i++)
		{
			if(!vis[i])
			dfs(adj,i,vis,st);
		}
		int ans[]=new int[v];
		int k=0;
		while(!st.empty())
		{
			ans[k++]=st.pop();
		}
		return ans;
	}
	public static void dfs(ArrayList<ArrayList<Integer>> adj,int i,boolean[] vis,Stack<Integer> st)
	{
		vis[i]=true;
		for(int x:adj.get(i))
		{
			if(!vis[x])
			dfs(adj,x,vis,st);
		}
		st.push(i);
	}
}