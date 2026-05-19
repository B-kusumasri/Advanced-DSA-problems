import java.util.*;
class DisjointSetNGroups
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no of ele's ");
		int n=sc.nextInt();
		System.out.println("enter no of relations ");
		int n1=sc.nextInt();
		System.out.println("enter no of queries ");
		int n2=sc.nextInt();
		int parent[]=new int[n];
		for(int i=0;i<n;i++)
		{
			parent[i]=i;
		}
		
		System.out.println("enter relations ");
		for (int i = 0; i < n1; i++) {
			int a = sc.nextInt();
			int b = sc.nextInt();
			union(parent,a,b); 
		}
		int queries[][] = new int[n2][2];
		System.out.println("Enter queries:");
		for (int i = 0; i < n2; i++) {
			queries[i][0] = sc.nextInt();
			queries[i][1] = sc.nextInt();
		}

		System.out.println("Query Results:");
		for (int i = 0; i < n2; i++) {
			int s = queries[i][0];
			int s1 = queries[i][1];
			System.out.println(find(parent, s) == find(parent, s1));
		}
		int res=count(parent,n);
		System.out.println("The no of groups are "+res);
	}
	public static int find(int parent[],int i)
	{
		if(parent[i]==i)
		return i;
		return find(parent,parent[i]);
	}
	public static void union(int parent[],int i,int j)
	{
		int i1=find(parent,i);
		int j1=find(parent,j);
		parent[i1]=j1;
	}
	public static int count(int parent[],int n)
	{	
		int c=0;
		for(int i=0;i<n;i++)
		{
			if(find(parent,i)==i)
			c++;
		}
		return c;
	}
		
}
		