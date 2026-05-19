import java.util.*;
class TopoSortBFSCycle  
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int V=sc.nextInt();
		int m=sc.nextInt();
		int edges[][]=new int[V][2];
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
		topoSort(V,adj);
	}
	public static void topoSort(int v,ArrayList<ArrayList<Integer>> adj)
	{
		int ind[]=new int[v];
		for(int i=0;i<v;i++)
		{
			for(int x:adj.get(i))
			{
				ind[x]++;
			}
		}
		Queue<Integer> q=new LinkedList<>();
		for(int i=0;i<v;i++)
		{
			if(ind[i]==0)
			q.offer(i);
		}
		int res[]=new int[v];
		int k=0;
		while(!q.isEmpty())
		{
			int x=q.poll();
			res[k++]=x;
			for(int x1:adj.get(x))
			{
				ind[x1]--;
				if(ind[x1]==0)
				q.offer(x1);
			}
		}
		if(k!=v)
		{
			System.out.println("it contains cycle");

		}
		else
		System.out.println("it contains not cycle");
	}
}