import java.util.*;
class BoyerMoreeUsingBadChars
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter large string");
		String text=sc.next();
		System.out.println("Enter pattern");
		String pattern=sc.next();
		boyerMoree(text,pattern);
	}
	public static void boyerMoree(String text,String pat)
	{
		int n=text.length();
		int m=pat.length();
		int bc[]=new int[256]; //for storing ascii of values of bad characters
		badCharacterHeurstic(pat,m,bc);
		int i=0;
		while(i<=n-m)
		{
			int j=m-1;
			while(j>=0 && pat.charAt(j)==text.charAt(i+j))
			{
				j--;
			}
			if(j<0)
			{
				System.out.println("The pattern found at "+i);
				if(i<n-m)
				i=i+m-bc[(int)text.charAt(i+m)];
				else
				i=i+1;
			}
			else
			i=i+Math.max(1,j-bc[(int)text.charAt(i+j)]);
		}
	}
	public static void badCharacterHeurstic(String pat,int m,int[] bc)
	{
		for(int i=0;i<256;i++)
		{
			bc[i]=-1;
		}
		for(int i=0;i<m;i++)		
		{
			bc[(int)pat.charAt(i)]=i;
		}
	}
}