import java.util.*;
class ConnectingHouses
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of vertices");
		int V=sc.nextInt();
		System.out.println("Enter no of edges");
		int M=sc.nextInt();
		int edges[][]=new int[M][2];
		System.out.println("Enter coordinate points");
		for(int i=0;i<M;i++)
		{
			edges[i][0]=sc.nextInt();
			edges[i][1]=sc.nextInt();
		}
		int w=Integer.MIN_VALUE;
		ArrayList<int[]> adj=new ArrayList<>();
		for(int i=0;i<V;i++)
		{
			for(int j=0;j<V;j++)
			{
				int x=Math.abs(edges[i][0]-edges[j][0]);
				int y=Math.abs(edges[i][1]-edges[j][1]);
				int z=x+y;
				w=Math.min(w,z);
				adj.add(new int[]{i,j,w});
			}
		}
		int[][] edge = new int[adj.size()][3];
        	for (int i = 0; i < adj.size(); i++) {
            		edge[i] =adj.get(i);
        	}
		int ans=findMST(V,edge);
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