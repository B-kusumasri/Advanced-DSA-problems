import java.util.*;
class Conflicting
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		ArrayList<ArrayList<Integer>>a=new ArrayList<>();
		for(int i=0;i<n;i++)
		{
			a.add(new ArrayList<Integer>());
		}
		for(int i=0;i<n;i++)
		{
			a.get(i).add(sc.nextInt());
			a.get(i).add(sc.nextInt());
		}
		printConflicts(a);
	}
	static void printConflicts(ArrayList<ArrayList<Integer>>a)
	{
		for(int i=1;i<a.size();i++)
		{
			for(int j=0;j<i;j++)
			{
				if(a.get(i).get(0)>a.get(j).get(0) && a.get(i).get(0)<a.get(j).get(1))
				{
					System.out.println(a.get(i)+" "+ a.get(j));
					break;
				}
			}
		}
	}
}