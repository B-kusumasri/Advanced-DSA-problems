import java.util.*;
class MaxLenOfSubStr
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);	
		System.out.println("enter s:");
		String s=sc.next();
		System.out.println("enter k:");
		int k=sc.nextInt();
		int res=maxLength(s,k);
		System.out.print("the max length of substrings of len k consisting of same characters:"+res);
	}
	public static int maxLength(String s,int k)
	{
		int n=s.length();
	int count = 0;
        int sameCharCount = 1;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                sameCharCount++;
            } else {
                sameCharCount = 1;
            }

            if (sameCharCount >= k) {
                count++;
            }
        }


        return count;
	}
}
			