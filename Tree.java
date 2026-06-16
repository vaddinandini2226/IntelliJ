package programs;
class Node
{
	int data;
	Node left;
	Node right;
	Node(int data)
	{
		this.data=data;
		this.left=null;
		this.right=null;
	}
}
class BinaryTree
{
	static void inOrder(Node root)
	{  //inorder
		/*if(root!=null)
		{
			inOrder(root.left);
			System.out.print(root.data+" ");
			inOrder(root.right);
		}
		//preorder
		if(root!=null)
		{
		    System.out.print(root.data+" ");
			inOrder(root.left);
			inOrder(root.right);
		}*/
		//postorrder
		if(root!=null)
		{
			inOrder(root.left);
			inOrder(root.right);
			System.out.print(root.data+" ");
		
		}
		

	}
}

public class Tree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Node root=null;
		root=new Node(10);
		root.left=new Node(20);
		root.right=new Node(30);
		root.left.left=new Node(40);
		root.right.left=new Node(50);
		root.right.right=new Node(60);
		BinaryTree.inOrder(root);
		
		
	/*	root=new Node(10);
		root.left=new Node(20);
		root.right=new Node(30);
		root.left.left=new Node(25);
		root.left.right=new Node(35);
		root.left.right.left=new Node(55);
		root.left.right.right=new Node(60);
		root.right.left=new Node(45);
		root.right.right=new Node(50);
		root.right.left.right=new Node(65);
		root.right.right.left=new Node(80);
		BinaryTree.inOrder(root);*/
		

	}

}
