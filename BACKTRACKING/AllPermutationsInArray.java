import java.util.*;
class AllPermutationsInArray
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n:");
		int n=sc.nextInt();
		List<Integer> a=new ArrayList<>();
		System.out.println("Enter array elements:");
		for(int i=0;i<n;i++)
		{
			a.add(sc.nextInt());
		}
		List<List<Integer>> res=find(a,n);
		for(List<Integer> i:res)
		System.out.println(i);

	}
	public static List<List<Integer>> find(List<Integer> a,int n)
	{
		List<List<Integer>> res=new ArrayList<>();
		find1(0,a,res);
		Collections.sort(res);
		return res;
	}
	public static void find1(int ind,List<Integer> a,List<List<Integer>> res)
	{
		if(ind==a.size())
		{
			res.add(new ArrayList<>(a));
			return;
		}
		for(int i=ind;i<a.size();i++)
		{
			swap(a,ind,i);
			find1(ind+1,a,res);
			swap(a,ind,i);
		}
	}
	public static void swap(List<Integer> a,int i,int j)
	{
		//Collections.swap(a,i,j);
		int temp = a.get(i);
    		a.set(i, a.get(j));
    		a.set(j, temp);
	}
}