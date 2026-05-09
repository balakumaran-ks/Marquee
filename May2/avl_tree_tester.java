/*
ROTATION METHOD EXPLANATION

			 10
			/  \
		  5    15           => In this case , the problem comes to 
		 / \									node 2 - grand child - no 																	
	   3    7									node 3 - child - no
	  /											node 5 - parent - no
	2											node 10 - grand parent - yes
	
so, if I give   reference of node : 10 to left rotation =>       10
															   /
															  5         OLD CODE : CHILD = P.LEFT 
															 / \                   CHILD.RIGHT = P
															3   7                   then, the node: 7 disappears , if it has a subtree all tree will disappear
														   /	
														 2				NEW CODE :  CHILD = P.LEFT
																					HOLD = CHILD.RIGHT
																					CHILD.RIGHT = P
																					P.LEFT = HOLD

																					Here we handle the node:7 to hold variable, then attach it to P.LEFT instead of null


 */

class console
{
    public static void gotoxy( int row, int col )
	{
	   System.out.printf("%c[%d;%dH", 27,row, col); 
	}
	public static void cls()
	{
	   for(int row = 1, col = 1; row < 40; row++)
	   {
		   System.out.printf("%c[%d;%dH", 27,row, col);
		  for( int iter = 0; iter < 100; iter++)
			    System.out.printf(" " );
	   }
	   gotoxy(1,1);
	}

}
class treenode
{
	int val;
	int height;
	treenode left;
	treenode right;
	
	treenode (int val)
	{
		this.val = val;
		height = 0;
		left = null;
		right = null;
	}
}

class avl_tree
{
	treenode root;
	int bf; // balance factor;
	
	void add(int key)
	{
		root = add_helper(root, key);
	}
	
	treenode add_helper(treenode parent, int key)
	{
			if(parent == null)
			{
				return new treenode(key);
			}
			
			if(key < parent.val)
			{
				parent.left = add_helper(parent.left, key);
			}
			else
			{
				parent.right = add_helper(parent.right, key);
			}
			
			parent.height = 1 + Math.max(getHeight(parent.left), getHeight(parent.right));
			
			bf = getHeight(parent.left) - getHeight(parent.right);
			
			if(bf > 1)
			{

				// Left Left
				if(key < parent.left.val) 
				{
					return rightRotation(parent);
				}
				
				// Left Right
				if(key > parent.left.val)
				{	
					parent.left = leftRotation(parent.left);
					return rightRotation(parent);
				}
			}
			
			if(bf < -1)
			{
				
				// Right Right
				if(key > parent.right.val)
				{
					return leftRotation(parent);
				}
				
				// Right Left
				if(key < parent.right.val)
				{
					parent.right = rightRotation(parent.right);
					return leftRotation(parent);
				}
			}

			
			return parent;
	}
	
	treenode leftRotation(treenode p) // p - parent
	{
		treenode child ;
		child = p.right; 			
						
		treenode hold;      // Explained on top of code
		hold = child.left;  // big flaw : we should not make the p.right = null  
							// It may lead to loss of reference of p.right subtree (if exists)
							// so we use hold variable for holding the reference of subtree(if exists) , if not, it simply acts as null
		child.left = p;
		p.right = hold;
		
		    
		p.height = 1 + Math.max(getHeight(p.left), getHeight(p.right));					 // bug : update parent height before the child 
		child.height = 1 + Math.max(getHeight(child.left), getHeight(child.right));		//    because parent goes lower to the child
		
		
		return child;
	}
	
	treenode rightRotation(treenode p) // p - parent
	{
		treenode child ;
		child = p.left;  			

		treenode hold;		 // Explained on top of code
		hold = child.right; // big flaw : we should not make the p.left = null  
							// It may lead to loss of reference of p.left subtree (if exists)
							// so we use hold variable for holding the reference of subtree(if exists) , if not, it simply acts as null

		child.right = p;
		p.left = hold;
		
		p.height = 1 + Math.max(getHeight(p.left), getHeight(p.right));          // bug : update parent height before the child 
		child.height = 1 + Math.max(getHeight(child.left), getHeight(child.right)); //    because parent goes lower to the child
		
		return child;
	}
	
	
	int getHeight(treenode node)
	{
		if(node == null)
			return -1;  // bug: we returned 0, it cause problem in weight calculation to previous node
		return node.height;
	}
	
	void inorder()
	{
		inorder_helper(root);
	}
	
	void inorder_helper(treenode root)
	{
		if(root == null)
		{
			return;
		}
		inorder_helper(root.left);
		System.out.printf("%d ", root.val);
		inorder_helper(root.right);
	}

	void draw()
	{
		drawTree( 1, 100 , root );
	}

	static int row = 4;
	void drawTree( int start  , int end ,  treenode dispptr)
	{
	   int col;
	   col = (end - start )/ 2 + start;
	   if(dispptr!= null)  
        {
            console.gotoxy(row,col);
            System.out.printf("%02d ",dispptr.val);
            row+=2;
            drawTree(start,end/2 + start/2,dispptr.left);
            drawTree(end/2  +start/2 + 1, end , dispptr.right);
            row-=2;
	    }
	}

	void displayTree() 
	{
        printTreeHelper(this.root, 0);
        System.out.println("---------------------------------");
    }

	void printTreeHelper(treenode node, int space) 
	{
        int count = 15; // Distance between levels
        
        if (node == null) {
            return;
        }
        space += count;
        printTreeHelper(node.right, space);

        // Print current node
        System.out.println();
        for (int i = count; i < space; i++) {
            System.out.print(" ");
        }
        System.out.println(node.val);

        printTreeHelper(node.left, space);
    }
	
}

class avl_tree_tester
{
	public static void main(String [] args)
	{
		avl_tree tree1 = new avl_tree();
		int [] arr = {21,26,30,9,4,14,28,18,15,10,2,3,7};
		int arr_ind;
		for(arr_ind = 0; arr_ind < arr.length;arr_ind++)
		{
			tree1.add(arr[arr_ind]);
		}
		
		tree1.draw();
        System.out.println();
		
		tree1.inorder();
		
	}
}