// infix to prefix

class stackNode
{
    String waiting;
	stackNode s_next;
	stackNode( String wait )
	{
	    waiting = wait;
		s_next = null;
	}
}

class stackStr
{
	stackNode top;
	void push ( String wait )
	{
	   stackNode snn = new stackNode ( wait );
	   snn.s_next = top;
	   top = snn;
	}
	String pop ()
	{
	   String giveBack = top.waiting;
	   top = top.s_next;
	   return giveBack;
	}
	boolean isEmpty()
	{
	    return top == null;
	}
    char peek ()
    {
	    return top.waiting.charAt(0);
    }	
}
class infix_2_prefix 
{
   String prefix;
   boolean isOperator( char ch )
   {
      String operands = "+-*/^%()";
	  return operands.contains( String.valueOf(ch) );
   }
   String get()
   {
      String giveBack = new String( prefix );
	  return giveBack;
   }
   int precedence( char ch )
   {
      if ( ch == '^' ) return 30;
      if ( ch == '*' ) return 20;
      if ( ch == '/' ) return 20;
      if ( ch == '%' ) return 20;
      if ( ch == '+' ) return 10;
      if ( ch == '-' ) return 10;
	  return 0;
 //     if ( ch == '^' ) return 30;
 //     if ( ch == '^' ) return 30;
 //     if ( ch == '^' ) return 30;
	  
   }
   infix_2_prefix( String infix )
   {
      stackStr operator = new stackStr();
	  stackStr operands = new stackStr();
	  int infixInd;
	  char use;
	  String operatorStr;
	  String operand1;
	  String operand2;
	  String combiOperand;
	  operatorStr ="";
	  operand1 = "";
	  operand2 ="";
	  combiOperand = "";
	  int usePrecedence;
	  int topStackPrec;
	  usePrecedence = 0;
	  topStackPrec = 0;
	  for( infixInd = 0 ; infixInd < infix.length(); infixInd++)
	  {
	     use = infix.charAt ( infixInd );
		 if ( use == ' ' )
		  continue;
	     System.out.printf("%c ", use );
		 if ( isOperator(use) == false  )
		 {
		    operands.push( String.valueOf( use ));
		 }
		 else if ( use == '(' || operator.isEmpty() == true)
		 {
		    operator.push ( String.valueOf( use ));
		 }
		 else if ( use == ')' )
		 {
		       while ( operator.peek() != '(')
               {
			       operatorStr = operator.pop();
				   operand2 = operands.pop();
				   operand1 = operands.pop();
				   combiOperand = operatorStr+operand1+operand2;
				   operands.push( combiOperand );
               }		
               operator.pop();			   
		 } else
		 {
		      usePrecedence = precedence ( use );
			  topStackPrec = precedence (operator.peek());
			  if ( usePrecedence > topStackPrec )
			      operator.push ( String.valueOf( use));
			  else	  
			  {
			      while ( operator.isEmpty() == false &&
				          operator.peek() != '(' &&
						  usePrecedence <= precedence (operator.peek()))
						  {
							   operatorStr = operator.pop();
							   operand2 = operands.pop();
							   operand1 = operands.pop();
							   combiOperand = operatorStr+operand1+operand2;
							   operands.push( combiOperand );
						  }
						 operator.push ( String.valueOf( use)); 
			  }
		 }
		 
		 
		 
	  }
	  while ( operator.isEmpty() == false )
	  {
		   operatorStr = operator.pop();
		   operand2 = operands.pop();
		   operand1 = operands.pop();
		   combiOperand = operatorStr+operand1+operand2;
		   operands.push( combiOperand );
	  }
	  prefix = operands.pop();
   }
}


class infix_2_prefix_tester
{
	public static void main( String [] parameters )
	{
		String inFixStr = "a + b* ( c^d- e) ^ ( f+g*h)-i";
		infix_2_prefix o1 = new infix_2_prefix ( inFixStr );
		System.out.printf("%s\n", inFixStr );
		System.out.printf("%s\n", o1.get() ) ;
		
	}
}