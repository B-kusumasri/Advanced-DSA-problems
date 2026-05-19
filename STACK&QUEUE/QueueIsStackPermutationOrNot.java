import java.util.*;
class QueueIsStackPermutationOrNot
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		int b[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		b[i]=sc.nextInt();
		if(isStackPermutation(a,b,n))
		System.out.println("The queue1 is stack permutation of queue2");
		else
		System.out.println("The queue1 is not stack permutation of queue2");
	}
	public static boolean isStackPermutation(int a[],int b[],int n)
	{
		Queue<Integer> q1=new LinkedList<>();
		Queue<Integer> q2=new LinkedList<>();
		Stack<Integer> st=new Stack<>();
		for(int i=0;i<n;i++)	
		{	
			q1.offer(a[i]);
			q2.offer(b[i]);
		}
		while(!q1.isEmpty())
		{
			int x=q1.poll();
			if(x!=q2.peek())
			st.push(x);
			else
			{
				q2.poll();
				while(!st.isEmpty())
				{
					if(st.pop()==q2.peek())
					q2.poll();
					else
					break;
				}
			}
		}
		if(st.isEmpty() && q1.isEmpty())
		return true;
		else
		return false;
	}
}

				
		