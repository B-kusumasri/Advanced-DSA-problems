import java.util.*;
class WordSearchDFS
{
	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		System.out.println("enter mXn");
		int m=scn.nextInt();
		int n=scn.nextInt();
		System.out.println("enter elements");
		int grid[][]=new int[m][n];
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				grrid[i][j]=scn.nextInt();
			}
		}
		String word=sc.next();
		boolean res=wordSearch(grid,m,n,word);
		
	}
	public static boolean wordSearch(int[][] img,int m,int n,String word)
	{
		char ch=word.charAt(0);
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(img[i][j]==ch)
				{
					sr=i;
					sc=j;
				}
			}
		}
		dfs(img,sr,sc,m,n);
		return true;
	}
	public static void dfs(int img[][],int sr,int sc,int m,int n)
	{
		if()
		return;
		img[sr][sc]=newColor;
		dfs(img,sr+1,sc,m,n,oldColor,newColor);
		dfs(img,sr-1,sc,m,n,oldColor,newColor);
		dfs(img,sr,sc+1,m,n,oldColor,newColor);
		dfs(img,sr,sc-1,m,n,oldColor,newColor);
	}
}