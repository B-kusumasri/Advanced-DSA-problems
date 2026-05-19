import java.util.*;
class TrieNode{
	TrieNode child[];
	boolean isLeaf;
	int c=0;
	int c1=0;
	public TrieNode()
	{
		child=new TrieNode[26];
		isLeaf=false;
		c=0;
		c1=0;
	}
}
	
class Trie{
	TrieNode root;
	public Trie()
	{
		root=new TrieNode();
	}
	public void insert(String str)
	{
		TrieNode curr=root;
		for(char ch:str.toCharArray())
		{
			int idx=ch-'a';
			if(curr.child[idx]==null)
			{
				curr.child[idx]=new TrieNode();
			}
			curr.child[idx].c++;
			curr=curr.child[idx];
		}
		curr.isLeaf=true;
		curr.c1++;
	}
	public boolean searchWord(String str)
	{
		TrieNode curr=root;
		for(char ch:str.toCharArray())
		{
			int idx=ch-'a';
			if(curr.child[idx]==null)
			return false;
			curr=curr.child[idx];
		}
		return curr.isLeaf;
	}
	public boolean wordBreak(String s)
	{
		int n=s.length();
		boolean dp[]=new boolean[n+1];
		dp[0]=true;
		for(int i=1;i<=n;i++)
		{
			for(int j=0;j<i;j++)
			{
				String str=s.substring(j,i);
				if(dp[j]&&searchWord(str))
				{
					dp[i]=true;
					break;		
				}
			}
		}
		return dp[n];
	}			
}
			
class WordBreak
{
	public static void main(String args[])
	{
		Trie tr=new Trie();
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("enter strings:");
		for(int i=0;i<n;i++)
		{
			String s=sc.next();
			tr.insert(s);
		}
		System.out.println("enter string:");
		String str=sc.next();
		System.out.println(tr.wordBreak(str));
	}
	
}