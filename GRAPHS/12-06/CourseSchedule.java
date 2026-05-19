import java.util.*;
class CourseSchedule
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
		boolean ans=course(V,adj);
		if(ans)
		System.out.println(ans);
		else
		System.out.println("false");
	
	}
	public static boolean course(int v,ArrayList<ArrayList<Integer>> adj)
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

		int k=0;
		while(!q.isEmpty())
		{
			int x=q.poll();
			k++;
			for(int x1:adj.get(x))
			{
				ind[x1]--;
				if(ind[x1]==0)
				q.offer(x1);
			}
		}
		if(k!=v)
		{
			return false;
		}
		else
		return true;
	}
}