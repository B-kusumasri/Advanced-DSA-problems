import java.util.*;
class LongestStrOfAllVowelsOrder
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);	
		System.out.println("enter string that contains only voewls:");
		String s=sc.next();
		int res=longestStr(s);
		System.out.print("The longest substring of all vowels in order "+res);
	}
	public static int longestStr(String s)
	{
		int max=Integer.MIN_VALUE;
		int j=0,c=0;
		for(int i=1;i<s.length();i++)
		{
			while(s.charAt(i)-'a'>s.charAt(j)-'a')
			{
				c++;
				if(s.charAt(i)-'a'==s.charAt(j)-'a')
				continue;
			}
			if(s.charAt(i)<s.charAt(j))
			j=i;
			max=Math.max(max,j-i+1);
		}
		return max;
	}
		
}
		
		