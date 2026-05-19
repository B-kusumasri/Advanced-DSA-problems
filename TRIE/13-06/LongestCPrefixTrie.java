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
	}
	
	public String largestPrefix()
	{
		String res=" ";
		int child=0;int index=-1;
		TrieNode curr=root;	
		while(true)
		{
			for(int i=0;i<26;i++)
			{
				if(curr.child[i]!=null)
				{
					child++;
					index=i;
				}
			}
			res+=(char)('a'+index);
			if(child>1 || curr.isLeaf)
			break;
			
			curr=curr.child[index];
		}
		return res;
	}				
		
}

class LongestCPrefixTrie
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
		String res=tr.largestPrefix();
		System.out.println("The longest common prefix is "+res);
	}
}