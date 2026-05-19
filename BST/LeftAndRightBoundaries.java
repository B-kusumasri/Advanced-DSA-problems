import java.util.*;
class Node
{
	public
	int data;
	Node left;
	Node right;
	Node(int val)
	{
		data=val;
		left=right=null;
	}
}


class LeftAndRightBoundaries
{
	static Node root=null;
	public static Node insert(Node root,int x)
	{
	if(root==null)
	{
		Node t=new Node(x);
		t.data=x;
		t.left=t.right=null;
		root=t;
		return root;
	}
	else if(root.data==x)
	return root;
	else if(x<root.data)
	root.left=insert(root.left,x);
	else
	root.right=insert(root.right,x);
	return root;
	}
	
	public static void leftBoundary(Node root)
	{
		if(root==null)
		System.out.println("no left boundaries");
		Node curr=root;
		while(curr!=null)
		{
			System.out.println(curr.data+" ");
			if(curr.left==null)
			curr=curr.right;
			else
			curr=curr.left;
			
		}
	}

	public static void rightBoundary(Node root)
	{
		if(root==null)
		System.out.println("no right boundaries");
		Node curr=root;
		while(curr!=null)
		{
			System.out.println(curr.data+" ");
			if(curr.right==null)
			curr=curr.left;
			else
			curr=curr.right;
		}
	}

	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no of nodes");
		int n=sc.nextInt();
		System.out.println("enter values of nodes");
		for(int i=0;i<n;i++)
		{
			int val=sc.nextInt();
			root=insert(root,val);
		}
		System.out.println("The left boundary nodes are ");
		leftBoundary(root);
		System.out.println("The right boundary nodes are ");
		rightBoundary(root);
	}
			
}

