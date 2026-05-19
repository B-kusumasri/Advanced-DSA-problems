import java.util.*;
class LongestSubStrWithEvenCountVowels
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int res=findTheLongestSubstring(s);
		System.out.println(res);
	}
	public static int findTheLongestSubstring(String s) {
        int maxLen=-1;
        int j=0,c=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            c++;
            while(c%2==1)
            {
                char ch1=s.charAt(j);
		if(ch1=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
		c--;
                j++;

            }
	   maxLen=Math.max(maxLen,(i-1)-j+1);
        }
	return maxLen;
    }
}