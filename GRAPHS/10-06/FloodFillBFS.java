import java.util.*;
class FloodFillBFS
{
	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		System.out.println("enter mXn");
		int m=scn.nextInt();
		int n=scn.nextInt();
		System.out.println("enter elements");
		int img[][]=new int[m][n];
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				img[i][j]=scn.nextInt();
			}
		}
		System.out.println("enter sr and sc");
		int sr=scn.nextInt();
		int sc=scn.nextInt();
		System.out.println("enter new color");
		int newColor=scn.nextInt();
		int[][] res=floodFill(img,sr,sc,m,n,newColor);
		for(int i=0;i<res.length;i++)
		{
			for(int j=0;j<res[0].length;j++)
			{
				System.out.print(res[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static int[][] floodFill(int[][] img,int sr,int sc,int m,int n,int newColor)
	{
		if(img[sr][sc]==newColor)
		return img;
		int oldColor=img[sr][sc];
		Queue<int[]> q=new LinkedList<>();
		q.offer(new int[]{sr,sc});
		int dx[]={0,0,1,-1};
		int dy[]={1,-1,0,0};
		while(!q.isEmpty())
		{
			int[] p=q.poll();
			for(int i=0;i<4;i++)
			{
				int x=p[0]+dx[i];
				int y=p[1]+dy[i];
				if(x>=0 && x<m && y>=0 &&y<n && img[x][y]==oldColor)
				{
					img[x][y]=newColor;
					q.offer(new int[]{x,y});
				}
			}
		}
		return img;
	}
}