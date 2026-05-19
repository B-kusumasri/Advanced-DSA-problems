//DP using tabulation
import java.util.*;
class MinOperToMakePalindrome
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		String s;
		int n=sc.nextInt();
		System.out.println("enter String:");
		s=sc.next();
		if(isPalindrome(s))
		System.out.println("The string is already palindrome");
		else{
			String rev="";
			for(int i=n-1;i>=0;i--)
			rev+=s.charAt(i);
			int res=lcs(s,rev,n);
			System.out.println("The minimun no of insertins to make string palindrome is "+res);
		}
	}
	public static boolean isPalindrome(String s) {
        	int i = 0;
        	int j = s.length() - 1;
		while (i < j) {
            		if (s.charAt(i) != s.charAt(j)) {
                		return false;
            		}
            		i++;
            		j--;
        	}
		return true;
	}


	public static int lcs(String s1,String s2,int n)
	{
		int[][] dp=new int[n+1][n+1];
		for(int i=1;i<n+1;i++)
		{
			for(int j=1;j<n+1;j++)
			{
				if(s1.charAt(i-1)==s2.charAt(j-1))
				dp[i][j]=dp[i-1][j-1]+1;
				else
				dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
			}
		}
		return n-dp[n][n];
	}
}