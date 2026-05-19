import java.util.*;
class PatternSearchBruteForce
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String text,pat;
		System.out.println("enter large text");
		text=sc.nextLine();
		System.out.println("enter pattern");
		pat=sc.next();
		patternSearch(text,pat);
	}
	public static void patternSearch(String text,String pat)
	{
		int n=text.length();
		int m=pat.length();
		int j;
		System.out.println("The starting positions of pattern in text");
		for(int i=0;i<n-m;i++)
		{
			for(j=0;j<m;j++)
			{
				if(pat.charAt(j)!=text.charAt(i+j))
				break;
			}
			if(j==m)
			{
				System.out.print(i+" ");
			}
		}
	}
}