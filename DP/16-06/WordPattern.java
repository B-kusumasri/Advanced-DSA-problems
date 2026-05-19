import java.util.*;
class WordPattern
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter pattern:");
		String pattern=sc.next();
		sc.nextLine();
		System.out.println("Enter collection of words with space:");
		String s=sc.nextLine();
		System.out.println(wordPattern(pattern,s));
	}
	public static boolean wordPattern(String pat,String str)
	{
		HashMap<Character,String> hm=new HashMap<>();
		HashMap<String,Character> hm1=new HashMap<>();
		String[] s=str.split(" ");
		for(int i=0;i<pat.length();i++)
		{
			char ch=pat.charAt(i);
			String word=s[i];
			if(hm.containsKey(ch))
			{
				if(!hm.get(ch).equals(word))
				return false;
			}
			else
			{
				if(hm1.containsKey(word))
				return false;
				hm.put(ch,word);
				hm1.put(word,ch);
			}
		}
		return true;		
	}
}
			
		
		