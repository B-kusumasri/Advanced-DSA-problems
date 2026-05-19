import java.util.*;
class ConnectingCities
{
	public static void main(String args[])
	{		
		Scanner sc=new Scanner(System.in);
		int V=sc.nextInt();
		int M=sc.nextInt();
		int cities[][]=new int[M][3];
		for(int i=0;i<M;i++)
		{
			cities[i][0]=sc.nextInt();
			cities[i][1]=sc.nextInt();
			cities[i][2]=sc.nextInt();
		}
		int ans=minCost(V,cities);
		System.out.println("The minimum cost is "+ans);
	}
	public static int minCost(int v,int cities[][])
	{
		int par[]=new int[v+1];
		for(int i=0;i<=v;i++)
		{
			par[i]=i;
		}
		Arrays.sort(cities,(x,y)->x[2]-y[2]);
		int cost=0;
		int count=0;
		for(int i=0;i<cities.length;i++)
		{
			int x=cities[i][0];
			int y=cities[i][1];
			int w=cities[i][2];
			if(find(par,x)!=find(par,y))
			{
				union(par,x,y);
				cost+=w;
				count++;
				if(count==v-1)
				break;
			}
		}
		int root=find(par, 1);
        	for(int i=2;i<=v;i++) {
            		if(find(par,i)!=root)
                	return -1;
        	}
		return cost;
	}
	public static int find(int par[],int i)	
	{
		if(par[i]==i)
		return i;
		return find(par,par[i]);
	}
	public static void union(int par[],int i,int j)
	{
		int i1=find(par,i);
		int j1=find(par,j);
		par[j1]=i1;
	}

}
		
			 