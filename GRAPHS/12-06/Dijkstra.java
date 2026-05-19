import java.util.*;
class Dijkstra
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of vertices");
		int V=sc.nextInt();
		System.out.println("Enter src");
		int src=sc.nextInt();
		int edges[][]=new int[V][3];
		System.out.println("Enter sr,sc,weight");
		for(int i=0;i<V;i++)
		{
			edges[i][0]=sc.nextInt();
			edges[i][1]=sc.nextInt();
			edges[i][2]=sc.nextInt();
		}
		int[] res=new int[V];
		res=dijkstra(V,edges,src);
		for(int i=0;i<V;i++)
		{
			System.out.print(res[i]+" ");
		}
	}
	public static int[] dijkstra(int V,int edges[][],int src)
	{
		ArrayList<ArrayList<ArrayList<Integer>>> adj=new ArrayList<ArrayList<ArrayList<Integer>>>();
		for(int i=0;i<V;i++)	
		{
			adj.add(new ArrayList<>());
		}
		for(int i=0;i<edges.length;i++)
		{
			int u=edges[i][0];
			int v=edges[i][1];
			int w=edges[i][2];
			ArrayList<Integer> e1=new ArrayList<>();
			e1.add(v);
			e1.add(w);
			adj.get(u).add(e1);
			ArrayList<Integer> e2=new ArrayList<>();
			e2.add(u);
			e2.add(w);
			adj.get(v).add(e2);
		}
		PriorityQueue<ArrayList<Integer>> pq=new PriorityQueue<>(Comparator.comparingInt(a->a.get(0)));
		int dist[]=new int[V];
		Arrays.fill(dist,Integer.MAX_VALUE);
		dist[src]=0;
		ArrayList<Integer> start=new ArrayList<>();
		start.add(0);
		start.add(src);
		pq.offer(start);
		while(!pq.isEmpty())
		{
			ArrayList<Integer> c=pq.poll();
			int d=c.get(0);
			int u=c.get(1);
			for(ArrayList<Integer> x:adj.get(u))
			{
				int v=x.get(0);
				int w=x.get(1);
				if(dist[v]>dist[u]+w)
				{
					dist[v]=dist[u]+w;
					ArrayList<Integer> t=new ArrayList<>();
					t.add(dist[v]);
					t.add(v);
					pq.offer(t);
				}
			}
		}
		return dist;
	}
}
			
	