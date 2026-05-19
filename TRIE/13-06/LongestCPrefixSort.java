import java.util.*;
class LongestCPrefixSort
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String[] str=new String[n];
		for(int i=0;i<n;i++)
		{
			str[i]=sc.next();
		}
		String res=longestPrefix(str,n);
		System.out.println("The longest common prefix is "+res);
	}
	public static String longestPrefix(String[] str,int n)
	{	
		String res=" ";
		Arrays.sort(str,(x,y)->x.compareTo(y));
		String s1=str[0];
		String s2=str[n-1];
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)==s2.charAt(i))
			res+=s1.charAt(i);
		}
		return res;
	}
		
}