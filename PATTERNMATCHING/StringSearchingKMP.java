import java.util.*;
class StringSearchingKMP
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String text,pat;
		System.out.println("enter large text");
		text=sc.nextLine();
		System.out.println("enter pattern");
		pat=sc.next();
		KMPSearch(text,pat);
	}
	public static void KMPSearch(String text,String pat)
	{
		int n=text.length();
		int m=pat.length();
		int lps[]=new int[m];
		computeLPS(pat,m,lps);
		int i=0,j=0;
		while(i<n)
		{
			if(pat.charAt(j)==text.charAt(i))
			{
				i++;
				j++;
			}
			if(j==m)
			{
				System.out.print(i-j+" ");
				j=lps[j-1];
			}
			else if(i<n && pat.charAt(j)!=text.charAt(i))
			{
				if(j!=0)
				j=lps[j-1];
				else
				i=i+1;
			}
		}
	}
	public static void computeLPS(String pat,int m,int lps[])
	{
		int len=0,i=1;
		lps[0]=0;
		while(i<m)
		{
			if(pat.charAt(i)==pat.charAt(len))
			{
				len++;
				lps[i]=len;
				i++;
			}
			else
			{
				if(len!=0)
				len=lps[len-1];
				else
				{
					lps[i]=len;
					i++;
				}
			}
		}
	}
}
	