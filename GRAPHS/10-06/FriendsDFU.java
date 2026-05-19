import java.util.*;
class FriendsDFU
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		int m=sc.nextInt();
		ArrayList<int[]> a =new ArrayList<>();
		for(int i=0;i<m;i++)
		{
			int x=sc.nextInt();
			int y=sc.nextInt();
			int z=sc.nextInt();
			a.add(new int[]{x,y,z});
			
		}
		int ans=earliestTime(a,n);
		System.out.println("The earlist moment is "+ans);
	}
	public static int earliestTime(ArrayList<int[]> a,int n)
	{
		int par[]=new int[n];
		for(int i=0;i<n;i++)
		{
			par[i]=i;
		}
		Collections.sort(a,(x,y)->x[2]-y[2]);
		for(int[] a1:a)
		{
			int x=a1[0];
			int y=a1[1];
			int t=a1[2];
			if(find(par,x)!=find(par,y))
			{
				union(par,x,y);
				n--;
			}
			if(n==1)
			return t;
		}
		return -1;
	}
	public static int find(int[] par,int i)
	{
		if(par[i]==i)
		return i;	
		return find(par,par[i]);
	}
	public static void union(int[] par,int i,int j)
	{
		int i1=par[i];
		int j1=par[j];
		par[i1]=j1;
	}
}