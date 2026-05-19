import java.util.*;
class GameWithString
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string");
		String s=sc.next();
		System.out.println("enter k");
		int k=sc.nextInt();
		int res=minValue(s,k);
		System.out.println("The minimum possible of the string after removing k characters "+res);
	}
	public static int minValue(String s, int k) {
        int a[]=new int[26];
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<s.length();i++)
        {
            a[s.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++)
        {
            if(a[i]!=0)
            pq.add(a[i]);
        }
        while(k>0)
        {
            int x=pq.poll();
            x--;
            pq.add(x);
            k--;
        }
        int ans=0;
        while(!pq.isEmpty())
        {
            int x=pq.poll();
            ans+=x*x;
        }
        return ans;
    }
}