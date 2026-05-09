

/*


                         a 
						/
					   b
                      /
                     c
                    /
                   d  
                  /
                 e 
				   \ 
				    f
				   /
				  g
				 /
				h
               /
              i 			   

process e 
process e.right 
a b c d e f g h i j k l m n o
0 1 1 2 2 2 2 3 3 3 3 3 3 3 3 

se a
so b c 
se g f e d 

s1
so h i j k l m n o



a b c g f e d h i j k l m n o

s1 LR 
s2 RL
a 
b C 
g f e d 
h i j k l m n o 

*/				 
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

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

class stack_node
{
	   tree_node waiting;
	   stack_node s_next;
	   stack_node( tree_node keep )
	   {
		   waiting = keep;
		   s_next = null;
	   }
}
class stack
{
	stack_node top;
	stack()
	{
		top = null;
	}
	void push ( tree_node keep )
	{
		stack_node nsn = new stack_node ( keep );// new stack node
		if ( top == null )
		{
			top = nsn;
		}
		else
		{
			nsn.s_next = top;
			top = nsn;
		}
	}
	boolean isEmpty()
	{
		return ( top == null ); 
	}
	tree_node pop()
	{
		if ( top == null )
		  return null;
	    tree_node giveBack = top.waiting;
		top = top.s_next;
		return giveBack;
	}
	
	
}

class que
{
	tree_node [] waitinginQ;
	int front;
	int rear;
	que ( int size )
	{
		  waitinginQ = new tree_node [ size ];
		  front = -1;
		  rear = -1;
	}
	
	void enq ( tree_node wait )
	{
		if ( front == -1)
		{
			front = 0;
			rear = 0;
			waitinginQ [ front ] = wait;
			return;
		}
		rear++;
		waitinginQ [ rear ]= wait;
	}
	boolean isEmpty()
	{
		if ( front == -1)
			return true;
		return false;
	}
	tree_node deq()
	{
		tree_node giveBack;
	    giveBack = waitinginQ [ front ];
		front++;
		if ( front > rear )
		{
			front = -1;
			rear  = -1;
		}
		return giveBack;
		
	}
	// q 0 1 2 3 4 5 6 7 8 9 10
	//   a c v b 
	//   f => 0, r -> 3
	//   1 2 3 4 
	
	
}
class tree_node
{
      int data;
	  tree_node left;
	  tree_node right;
	  
	  tree_node ( int data )
	  {
	      this.data = data;
		  left = null;
		  right = null;
	  }
	  
}

class bst_tree
{
     tree_node root;
	 int non;
	 
	 bst_tree ()
	 {
	    root = null;
		non = 0;
	 }
	 void levelOrder()
	 {
		 que ourQ = new que ( non );
		 ourQ.enq ( root );
		 tree_node proc;
		 
		 while ( ourQ.isEmpty() == false )
		 {			 
		 proc = ourQ.deq();
		 System.out.printf("%d ", proc.data);
		 if ( proc.left != null )
			 ourQ.enq( proc.left);
		 if ( proc.right != null )
			 ourQ.enq( proc.right);
        		 
         }		 
		 
		 
		 
		 
		 
	 }
	 void zigzag()
	 { 
		 // s1 [] RL 
		 // s2 [] LR 
		 // s1 [a] RL 
		 // s2 [cb] LR 
		 // s1 [defg] RL
		 // s2 [onmlkjih]
		 stack s1 = new stack();
		 stack s2 = new stack();
		 tree_node proc; 
		 s1.push( root );
		 
	while ( s1.isEmpty() == false || s2.isEmpty() == false )
	{
		 while ( s1.isEmpty() == false )
		 {
			 proc = s1.pop();
			 System.out.printf("%d ", proc.data);
			 if ( proc.right != null )
				 s2.push( proc.right);
			 if ( proc.left != null )
				 s2.push( proc.left );
		 }
		 System.out.println();
		 while ( s2.isEmpty() == false )
		 {
			 proc = s2.pop();
			 System.out.printf("%d ", proc.data);
		if ( proc.left != null )
				 s1.push( proc.left );			 
			 if ( proc.right != null )
				 s1.push( proc.right);
			 
		 }
		 System.out.println();
		 
		 
	}	 
		 

	 }
	 void inOrder_iter_asc ( )
	 {
		 stack s = new stack ();
		 tree_node process;
		 
		 process = root ;
		 // go left 
		 // pop and process 
		 // process right 
	do 	
	{	 
		 while ( process != null )
		 {
			 s.push ( process );
			 process = process.left ;
		 }
		 process = s.pop();
		 System.out.printf("%d ", process.data );
		 process = process.right;
	 } while ( s.isEmpty() == false ||  process != null );
		 
		 
	 }
	 void preOrder_iter ( )
	 {
		
	
		tree_node process = root;
		stack s = new stack();
		do {
			
			while (process != null) {
				System.out.printf("%d ", process.data);
				s.push(process);
				process = process.left;
			}
			process = s.pop();
			process = process.right;
		} while (s.isEmpty() == false || process != null);

		 
	 }
	 
	 void inOrder_iter_desc ( )
	 {
		 stack s = new stack ();
		 tree_node process;
		 
		 process = root ;
		 // go left 
		 // pop and process 
		 // process right 
	do 	
	{	 
		 while ( process != null )
		 {
			 s.push ( process );
			 process = process.right  ;
		 }
		 process = s.pop();
		 System.out.printf("%d ", process.data );
		 process = process.left ;
	 } while ( s.isEmpty() == false ||  process != null );
		 
		 
	 }
	 void inOrder_iter1 ( )
	 {
		 stack s = new stack ();
		 tree_node process;
		 
		 process = root ;
		  s.push ( process );
	do 	
	{	 
		 while ( process != null )
		 {
		    process = process.left ;
			s.push( process );
		 }
		 process = s.pop();
		 if ( process != null )
		 {
		 System.out.printf("%d ", process.data );
		 process = process.right;
		 s.push( process );
		 //process=s.pop();
		 }
	 } while ( s.isEmpty() == false );
		 
		 
	 }

	 void addNode( int data )
	 {
	    tree_node nn = new tree_node ( data );
		// not populated
        if ( root == null )
		{
		    root = nn;
			non = 1;
			return;
		}
		tree_node trav;
		tree_node prev;
		prev = null;
		for( trav = root; trav != null; prev = trav,
		      trav = data > trav.data ? trav.right: trav.left);
		
		if ( data > prev.data )
		    prev.right = nn;
		else
            prev.left   = nn		;
		non++;
	 }
	 
	 void inOrder()
	 {
		 inOrder_helper( root );
	 }
	 void inOrder_helper ( tree_node process )
	 {
		 if ( process == null )
			     return;
	     inOrder_helper ( process.left );
		 System.out.printf("%d ", process.data );
		 inOrder_helper ( process.right );
		 
	 }
	 void preOrder()
	 {
		 preOrder_helper( root );
	 }
	 void preOrder_helper ( tree_node process )
	 {
		 if ( process == null )
			     return;
	     System.out.printf("%d ", process.data );		 
	     preOrder_helper ( process.left );
		 preOrder_helper ( process.right );
		 
	 }
	 void postOrder()
	 {
		 postOrder_helper( root );
	 }
	 void postOrder_helper ( tree_node process )
	 {
		 if ( process == null )
			     return;
	     		 
	     postOrder_helper ( process.left );
		 postOrder_helper ( process.right );
		 System.out.printf("%d ", process.data );
		 
	 }
     void draw()
	 {
		 drawTree ( 1, 100 , root );
	 }
	 static int row = 4;
	void drawTree( int start  , int end ,  tree_node dispptr)
	{
	   int col;
	   col = (end - start )/ 2 + start;
	   if(dispptr!= null)  {
	   console.gotoxy(row,col);
	   System.out.printf("%02d ",dispptr.data);
	   row+=2;
	   drawTree(start,end/2 + start/2,dispptr.left);
	   drawTree(end/2  +start/2 + 1, end , dispptr.right);
	   row-=2;
	   }
	}
	int inOrderSuccessor ( int value )
	{
		tree_node trav=root;
		int successor=0;
		while(trav!=null)
		{
			if(trav.data>value)
			{
				successor=trav.data;
				trav=trav.left;
			}
			else{
				trav=trav.right;
			}
		}
		return successor;
	}
	int inOrderPredecessor ( int value )
	{
		tree_node trav=root;
		int Predecessor=0;
		while(trav!=null)
		{
			if(trav.data<value)
			{
				Predecessor=trav.data;
				trav=trav.right;
			}
			else{
				trav=trav.left;
			}
		}
		return Predecessor;
	}

    int  inSucc_pred ( int value )
	{
	//	Integer retVal = new Integer[2];
		return -1;
	}
	int height()
	{
		return heightFinder ( root );
	}
	private int heightFinder ( tree_node proc )
	{
		if ( proc == null )
		   return -1;
		int lh = heightFinder ( proc.left ) + 1 ;
		int rh = heightFinder ( proc.right ) + 1;
		return  lh > rh ? lh   : rh ;
	}

}


class bst_tree_tester
{
	public static void main( String [] parameters )
	{
		//int [] arr = { 40,20,60,10,30,50,70,5,15,25,35,45,55,65,75};
		int [] arr = {80,70,90,60,75,84,100,55,65,72,77,82,87,95,120,35,56,115,150,113};
		int arr_ind;
		bst_tree tree1 = new bst_tree();
		for( arr_ind =  0; arr_ind < arr.length; arr_ind++)
		    tree1.addNode ( arr [ arr_ind ]);
		
		//tree1.inOrder_iter_asc ();
		//System.out.printf("\n");
		//tree1.inOrder_iter_desc();
		tree1.draw();
		//tree1.preOrder_iter();
		//console.cls();
		//tree1.preOrder_iter();
		//System.out.println();
		//tree1.zigzag();
		//System.out.println();
		//tree1.levelOrder();
		System.out.printf("\n%d \n",tree1.inOrderSuccessor(90));
		System.out.printf("\n%d \n",tree1.inOrderPredecessor(90));
		System.out.printf("\n%d \n",tree1.height());


		
		
	}
}



