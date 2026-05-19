import java.util.*;
class CountOfSubStrVowelsSW
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String");
		String s=sc.next();
		System.out.println("enter k");
		int k=sc.nextInt();
		System.out.println("enter x");
		int x=sc.nextInt();
		int res=countOfSubStr(s,k,x);
		System.out.println("The no of substrings of length k that contains exactly x no of voewls "+res);
	}
	public static int countOfSubStr(String s,int k,int x)
	{
		char ch[]=s.toCharArray();
		int n=ch.length;
		int c1=0,c2=0;
		for(int i=0;i<k;i++)
		{		
			if(ch[i]=='a' || ch[i]=='e' ||ch[i]=='i' ||ch[i]=='o' ||ch[i]=='u')
			c1++;
		}
		if(c1==x)
		c2++;
		for(int i=k;i<n;i++)
		{
			if(ch[i-k]='a'||ch[i-k]='e'||ch[i-k]='i'||ch[i-k]='o'||ch[i-k]='u')
			c1--;
			if(ch[i]=='a' || ch[i]=='e' ||ch[i]=='i' ||ch[i]=='o' ||ch[i]=='u')
			c1++;
			if(c1==x)
			c2++;
		}		
		return c2;
	}
}		