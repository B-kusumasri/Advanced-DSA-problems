import java.util.*;
class BipariteBFS{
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
		boolean res=isBiparite(V,edges);
		if(res==true)
		System.out.println("the graph is biparite "+res);
		else
		System.out.println("the graph is not biparite "+res);
	}
	public static boolean isBiparite(int V,int edges[][])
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
			adj.get(y).add(x);
		}
		int colors[]=new int[V];
		Arrays.fill(colors,-1);
		for(int i=0;i<V;i++)
		{
			if(colors[i]==-1)
			{
				Queue<Integer> q=new LinkedList<>();
				colors[i]=0;
				q.offer(i);
				while(!q.isEmpty())
				{
					int x=q.poll();
					for(int x1:adj.get(x))
					{
						if(colors[x1]==-1)
						{
							colors[x1]=1-colors[x];
							q.offer(x1);
						}
						else if(colors[x1]==colors[x])
						return false;
					}
				}
			}
		}
		return true;
	}
}
