import java.util.*;
class CountOfSubStrVowels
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
		for(int i=0;i<=n-k;i++)
		{
			for(int j=i;j<i+k;j++)
			{
				if(ch[j]=='a' || ch[j]=='e' || ch[j]=='i' || ch[j]=='o' || ch[j]=='u')			
				c1++;
			}
			if(c1==x)		
			c2++;
			c1=0;
		}
		return c2;
	}
}		