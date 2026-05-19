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
		if(curr.isLeaf==true)
		curr.c1++;
	}
	public int searchWord(String str)
	{
		TrieNode curr=root;
		for(char ch:str.toCharArray())
		{
			int idx=ch-'a';
			if(curr.child[idx]==null)
			return 0;
			curr=curr.child[idx];
		}
		return curr.c1;
	}
	public int searchPrefix(String str)
	{
		TrieNode curr=root;
		for(char ch:str.toCharArray())
		{
			int idx=ch-'a';
			if(curr.child[idx]==null)
			return 0;
			curr=curr.child[idx];
		}
		return curr.c;
	}
}
			
class TrieWordCount
{
	public static void main(String args[])
	{
		Trie tr=new Trie();
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			String s=sc.next();
			tr.insert(s);
		}
		System.out.println("Enter word to be search");
		String s1=sc.next();	
		System.out.println(s1+" found "+tr.searchWord(s1)+" times");
		System.out.println("Enter prefix to be search");
		String s2=sc.next();	
		System.out.println(s2+" found "+tr.searchPrefix(s2)+" times");
		
	}
}