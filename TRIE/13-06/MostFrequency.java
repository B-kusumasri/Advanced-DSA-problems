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
	public int countWord(String str)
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
	public String highestFrequency(String[] str)
	{
		String res=" ";
		int max=-1;
		for(String s:str)
		{
			int c=countWord(s);
			if(c>max)
			{
				max=c;
				res=s;
			}
		}
		return res;
		
	}				
		
}

class MostFrequency
{
	public static void main(String args[])
	{
		Trie tr=new Trie();
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String str[]=new String[n];
		for(int i=0;i<n;i++)
		{
			str[i]=sc.next();
			tr.insert(str[i]);
		}
		String res=tr.highestFrequency(str);
		System.out.println("The longest common prefix is "+res);
	}
}