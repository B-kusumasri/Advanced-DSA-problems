import java.util.*;
class TrieNode{
	Map<Character,TrieNode> child;
	boolean isLeaf;
	int c=0;
	int c1=0;
	public TrieNode()
	{
		child=new HashMap<>();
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
			if(curr.child.get(ch)==null)
			{
				curr.child.put(ch,new TrieNode());
			}
			curr.c++;
			curr=curr.child.get(ch);
		}
		curr.isLeaf=true;
		if(curr.isLeaf==true)
		curr.c1++;
	}
	public boolean searchWord(String str)
	{
		TrieNode curr=root;
		for(char ch:str.toCharArray())
		{
			if(curr.child.get(ch)==null)
			return false;
			curr=curr.child.get(ch);
		}
		return curr.isLeaf;
	}
	public boolean searchPrefix(String str)
	{
		TrieNode curr=root;
		for(char ch:str.toCharArray())
		{
			if(curr.child.get(ch)==null)
			return false;
			curr=curr.child.get(ch);
		}
		return true;
	}
}
			
class TrieUsingHashMap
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
		if(tr.searchWord(s1))
		System.out.println(s1+" found as a word");
		else
		System.out.println(s1+" found as a prefix not a word");
		System.out.println("Enter prefix to be search");
		String s2=sc.next();	
		if(tr.searchPrefix(s2))
		System.out.println(s2+" found as a prefix");
		else
		System.out.println(s1+" not found as a prefix");
	}
}