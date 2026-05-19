import java.util.*;
class InterLeaveQueue
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Queue<Integer> q=new LinkedList<>();
		System.out.println("enter even size");
		int n=sc.nextInt();
		System.out.println("enter elements into queue ");
		for(int i=0;i<n;i++)
		{
			q.offer(sc.nextInt());
		}
		reArrange(q,n);
	}
	public static void reArrange(Queue<Integer> q,int n)
	{
		Stack<Integer> st=new Stack<>();
		for(int i=0;i<n/2;i++)		
		{
			st.push(q.poll());
		}	
		while(!st.empty())
		{
			q.offer(st.pop());
		}
		for(int i=0;i<n/2;i++)
		{
			q.offer(q.poll());
		}
		for(int i=0;i<n/2;i++)
		{
			st.push(q.poll());
		}
		for(int i=0;i<n/2;i++)
		{
			q.offer(st.pop());
			q.offer(q.poll());
		}
		for(int i=0;i<n;i++)
		{
			int x=q.poll();
			System.out.print(x+" ");
		}
	}
}
		