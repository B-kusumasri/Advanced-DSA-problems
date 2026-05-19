import java.util.*;
class noOfWaysToReachDest
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n");
		int n=sc.nextInt();
		System.out.println("enter m");
		int m=sc.nextInt();
		System.out.println("enter source");
		int sr=sc.nextInt();
		int src=sc.nextInt();
		System.out.println("enter destination");
		int dr=sc.nextInt();
		int dc=sc.nextInt();
		int a[][]=new int[n][m];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		int res=allPaths(a,n,m,sr,src,dr,dc);
		System.out.println("the no of paths from source to destination is "+res);
		
	}
	public static int allPaths(int a[][],int n,int m,int sr,int src,int dr,int dc)
	{
		int cnt=0;
		Queue<int[]> q=new LinkedList<>();
		q.offer(new int[]{sr,src});
		int dx[]={0,0,1,-1};
		int dy[]={1,-1,0,0};
		while(q.isEmpty())
		{
			int p[]=q.poll();
			for(int j=0;j<4;j++)
			{
				int b=p[0];
				int c=p[1];
				int x=p[0]+dx[j];
				int y=p[1]+dy[j];
				if(x==dr && y==dc)
				cnt++;
				if(x>=0 && x<n && y>=0 && y<m && a[x][y]<a[b][c])
				{
					q.offer(new int[]{x,y});
				}
			}
		}
		return cnt;
	}
}