import java.util.*;
class LongestStrOfAllVowelsOrder
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);	
		System.out.println("enter string that contains only voewls:");
		String s=sc.next();
		System.out.print("The longest substring of all vowels in order "+longestStr(s);
	}
	public static int longestStr(String s)
	{
		int j=0,c=0;
		for(int i=1;i<s.length();i++)
		{
			while(s.charAt(i)-'a'>s.charAt(j)-'a')
			{
				c++;
				if(.charAt(i)-'a'==s.charAt(j)-'a')
				continue;
			}
			max=Math.max(max,j-i+1);
		}
	}
		
}
		
		