import java.util.*;
class RottenOranges{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		int[][] grid=new int[m][n];
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				grid[i][j]=sc.nextInt();
			}
		}
		int res=rottenOranges(grid,m,n);
		System.out.println("The minimum no.of minutes required "+res);
	}
		
	public static int rottenOranges(int[][] grid,int m,int n) {
        	Queue<int[]> q = new LinkedList<>();
        	int total=0;
        	for(int i=0;i<m;i++)
		{
            		for(int j=0;j<n;j++){
                		if(grid[i][j]==2)
                		q.offer(new int[]{i,j});
                		if(grid[i][j]!=0)
                		total++;
            		}
        	}
        	if(total==0)
        	return 0;
        	int total1=0,ans=0;
        	int dx[]={0,0,1,-1};
        	int dy[]={1,-1,0,0};
        	while(!q.isEmpty()){
            		int n1=q.size();
            		total1=total1+n1;
            		for(int i=0;i<n1;i++){
                		int[] p=q.poll();
                		for(int j=0;j<4;j++){
                    			int x=dx[j]+p[0];
                    			int y=dy[j]+p[1];
                    			if(x < 0 || x >= m || y < 0 || y >= n || grid[x][y] != 1)
                    			continue;
                    			grid[x][y]=2;
                    			q.offer(new int[]{x,y});
                		}
            		}
			if(q.size()!=0)
                		ans=ans+1;
        	}
        	if(total==total1)
        	return ans;
        	else
        	return -1;
    	} 
}