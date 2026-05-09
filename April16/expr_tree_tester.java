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
class t_node
{

	  char opera_tor_and;
	  t_node left;
	  t_node right;
	  
	  t_node ( char ch )
	  {
		      opera_tor_and = ch;
			  left = null;
			  right=null;
	  }
}
class tree 
{
	static int row = 4;
   boolean isOperand( char ch )
   {
      if ( ch >= 'a' && ch <= 'z' ||
	       ch >= 'A' && ch <= 'Z' ||
		   ch >= '0' &&  ch <= '9' )
		   return true;
		   return false;
   }
    t_node root;
	
	tree ( String expr )
	{
		// 3:19
		stack_tree  procStack = new stack_tree ();
		int exprInd;
		char use;
		for( exprInd = 0; exprInd < expr.length(); exprInd++)
		{
			use = expr.charAt( exprInd );
		 	if ( isOperand( use ) == true )
			{
				t_node nn = new t_node ( use );
				procStack.push ( nn );
			}
			else
			{
				t_node nn = new t_node ( use );
				nn.right = procStack.pop();
				nn.left = procStack.pop();
				procStack.push ( nn );
				
			}
		}
		
	
	root=procStack.pop();
	draw( );
	}
     void draw()
	 {
		 drawTree ( 1, 100 , root );
	 }
	 
	void drawTree( int start  , int end ,  t_node dispptr)
	{
	   int col;
	   col = (end - start )/ 2 + start;
	   if(dispptr!= null)  {
	   console.gotoxy(row,col);
	   System.out.printf("%c ",dispptr.opera_tor_and);
	   row+=2;
	   drawTree(start,end/2 + start/2,dispptr.left);
	   drawTree(end/2  +start/2 + 1, end , dispptr.right);
	   row-=2;
	   }
	}
	int solve()
	{
		return solve_helper ( root );
	}
	int  solve_helper ( t_node proc )
	{
		if ( proc.opera_tor_and >= '0' 
		&& proc.opera_tor_and <= '9' )
			return proc.opera_tor_and - '0';
		int lValue;
		int rValue;
		lValue = solve_helper( proc.left );
		rValue = solve_helper( proc.right );
		switch ( proc.opera_tor_and )
		{
			case '+' : return lValue + rValue;
			case '-' : return lValue - rValue;
			case '*' : return lValue * rValue;
			case '/' : return lValue / rValue;
			case '%' : return lValue % rValue;
			case '^' : 
			int res;
			int mctr; // multiply ctr
			for(res = 1, mctr = 0; mctr < rValue ; res*=lValue, mctr++);
			  
			return res;
			
		}
		return 0;
	}
	
	
}

class stack_tnode
{
     t_node safe;
     stack_tnode s_next;
     stack_tnode ( t_node keep )
	 {
		 safe = keep;
		 s_next = null;
	 }		 
}
class stack_tree 
{
	stack_tnode top;
	stack_tree ( )
	{
		top = null;
	}
	void push ( t_node keep )
	{
		stack_tnode snn = new stack_tnode ( keep );
		if ( top == null )
		{
			top = snn;
		}
		else
		{
			snn.s_next = top;
			top = snn;
		}
	}
	t_node pop ()
	{
		t_node giveBack = top.safe;
		top = top.s_next;
		return giveBack;
	}
}	
class stack_char
{
   int top;
   char [] opers; 
   stack_char ( int size )
   {
        opers = new char [ size ];
	   top = -1;
   }
   void push ( char ch )
   {
      top++;
	  opers [ top ] = ch;
   }
   char pop()
   {
       char giveBack;
	   giveBack = opers [ top ];
	   top --;
	   return giveBack;
   }
   boolean isEmpty ()
   {
       return top==-1;
   }
   char peek()
   {
      return opers[top];
   }
}


class expr_tree 
{

   String inFix_str ;
   String preFix_str ;
   String postFix_str ;
   int solve()
   {
	   tree po_f_tree  = new tree(postFix_str);
	   return po_f_tree.solve();
   }
   boolean isOperand( char ch )
   {
      if ( ch >= 'a' && ch <= 'z' ||
	       ch >= 'A' && ch <= 'Z' ||
		   ch >= '0' &&  ch <= '9' )
		   return true;
		   return false;
   }
   int precedence( char ch )
   {
       switch ( ch )
	   {
	      case '*':
		  case '/':
		  case '%': return 10;
		  case '+':
		  case '-': return 5;
		  case '^': return 20;
		//  case ')': 0
	   }
	   return 0;
   }
   expr_tree ( String str )
   {
    // get all forms
	inFix_str = new String ( str );
	postFix_str = postFixConverter ( str  );
	 
   }
   String inFix ()
   {
      return inFix_str;
   }
   String postFix()
   {
	   return postFix_str;
   }
   String postFixConverter ( String inp )
   {
       stack_char stc = new stack_char ( inp.length() );
	   String resStr = "";
	   int inpInd;
	   char use; 
	   int currPrec=0;
	   for( inpInd = 0 ; inpInd < inp.length(); inpInd ++)
	   {
	      use = inp.charAt ( inpInd );
		  if ( isOperand ( use ) == true )
			  resStr += use;
		  else if ( stc.isEmpty() == true ||
		            use == '(' )
			    stc.push( use );
		  else if ( use == ')')
		  {
			  while ( stc.peek() != '(')
				  resStr += stc.pop();
			  
			  stc.pop();
		  }			  
		  else 
		  {
			     currPrec = precedence ( use );
				 while ( stc.isEmpty() == false && 
				 currPrec <= precedence(stc.peek()))
				 {
					 resStr += stc.pop();
				 }
				 stc.push( use );
		  }
          				 
	   }
	   while ( stc.isEmpty() == false )
	   {
	       resStr += stc.pop();
	   }
	   return resStr;
   }
   
   
}



















































class expr_tree_tester
{
	public static void main( String [] parameters )
	{
        String expr = "a+b*c";
		expr = "((3+6)*(2+8))*((8/2)*(3^5))";
		//expr_tree expr1 = new expr_tree ("((3+6)*(2+8))*((8/2)*(3^5))" );
       expr_tree expr1 = new expr_tree (expr );
       
	  // System.out.printf("\n\n\n\n\n\n\n\n\n%s\n", expr1.inFix());
	   expr1.solve();
     //   System.out.prinf("\n\n\n\n\n\n\n\n\n%s\n", expr1.preFix());
     //   System.out.printf("%s\n", expr1.postFix());
     //   System.out.prinf("%s\n", expr1.draw());
        System.out.printf("\n\n\n\n\n\n\n\n\n res = %d\n", expr1.solve());
		
		
	}
} 