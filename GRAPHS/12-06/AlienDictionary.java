import java.util.*;
class AlienDictionary
{
	public static void main(String args[])
	{		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String str[]=new String[n];
		System.out.println("enter Strings");
		for(int i=0;i<n;i++)
		{
			str[i]=sc.next();
		}
		String res=findOrder(str);
		System.out.print("The final order is "+res);
	}
	public static String findOrder(String[] words)
	{
		ArrayList<ArrayList<Integer>> adj=new ArrayList<ArrayList<Integer>>();
		for(int i=0;i<26;i++)
		{
			adj.add(new ArrayList<>());
		}
		int[] ind=new int[26];
		boolean[] exist=new boolean[26];
		for(String w:words)
		{
			for(char ch:w.toCharArray())
			{
				exist[ch-'a']=true;
			}
		}
		for(int i=0;i<words.length-1;i++)
		{
			String w1=words[i];
			String w2=words[i+1];
			int l=Math.min(w1.length(),w2.length());
			int j=0;
			while(j<l && w1.charAt(j)==w2.charAt(j))
			j++;
			if(j<l)
			{
				int u=w1.charAt(j)-'a';
				int v=w2.charAt(j)-'a';
				adj.get(u).add(v);
				ind[v]++;
			}
			else if(w1.length()>w2.length())
			return " ";
		}
		Queue<Integer> q=new LinkedList<>();
		for(int i=0;i<26;i++)
		{
			if(exist[i] && ind[i]==0)
			q.offer(i);
		}
		StringBuilder res=new StringBuilder();
		while(!q.isEmpty())
		{
			int curr=q.poll();
			res.append((char)(curr+'a'));
			for(int x:adj.get(curr))
			{
				ind[x]--;
				if(ind[x]==0)
				q.offer(x);
			}
		}
		for(int i=0;i<26;i++)
		{
			if(exist[i] && ind[i]!=0)
			return " ";
		}
		return res.toString();
	}
}
		 
		