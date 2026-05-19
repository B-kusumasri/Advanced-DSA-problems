import java.util.*;
class AllPermutationsInStr
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter string:");
		String s=sc.next();
		List<String> res=find(s);
		System.out.println("the all permutations of a given string");
		for(String x:res)
		System.out.print(x+" ");
	}
	public static List<String> find(String s)
	{
		List<String> res=new ArrayList<>();
		StringBuilder sb=new StringBuilder(s);
		find1(0,sb,res);
		Collections.sort(res);
		return res;
	}
	public static void find1(int ind,StringBuilder s,List<String> res)
	{
		if(ind==s.length())
		{
			res.add(s.toString());
			return;
		}
		for(int i=ind;i<s.length();i++)
		{
			swap(s,ind,i);
			find1(ind+1,s,res);
			swap(s,ind,i);
		}
	}
	public static void swap(StringBuilder s,int i,int j)
	{
		char ch=s.charAt(i);
		s.setCharAt(i,s.charAt(j));
		s.setCharAt(j,ch);
	}
}