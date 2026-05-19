import java.util.*;
class DisjointSet
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no of ele's ");
		int n=sc.nextInt();
		System.out.println("enter no of relations ");
		int n1=sc.nextInt();
		int parent[]=new int[n];
		for(int i=0;i<n;i++)
		{
			parent[i]=i;
		}
		for(int i=0;i<n1;i++)
		{
			System.out.println("enter first ele to relate ");
			int x=sc.nextInt();
			System.out.println("enter second ele to relate ");
			int y=sc.nextInt();
			union(parent,x,y);
		}
		System.out.println("enter first ele ");
		int s=sc.nextInt();
		System.out.println("enter second ele ");
		int s1=sc.nextInt();
		System.out.println(find(parent,s)==find(parent,s1));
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
}
		