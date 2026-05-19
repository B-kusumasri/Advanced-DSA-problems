import java.util.*;
class  DiffDSU1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int p[]=new int[n+1];
        int s[]=new int[n+1];
        for(int i=1;i<=n;i++){
            p[i]=i;
            s[i]=1;
        }
        for(int i=0;i<q;i++)
        {
            int x=sc.nextInt();
            int y=sc.nextInt();
            union(p,x,y,s);
	    PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
	     PriorityQueue<Integer> pq1 = new PriorityQueue<>();
            for (int j = 1; j <= n; j++) {
                if (s[j] > 0) {  
                    pq.add(s[j]);
		    pq1.add(s[j]);
                }
            }
       	    System.out.print(pq.peek()-pq1.peek());
        }     
    }
    static int find(int p[],int x)
    {
        if(p[x]==x)
        return x;
        return find(p,p[x]);
    }
    static void union(int []p,int x,int y,int s[])
    {

	int x1=find(p,x);
        int y1=find(p,y);
        if(x1!=y1)
        {
            p[y1]=x1;
            s[x1]=s[x1]+s[y1];
            s[y1]=-1;
            
	}
    }
}