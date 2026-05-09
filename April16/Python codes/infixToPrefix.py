'''
	  
	  
	  while ( operator.isEmpty() == false )
	  {
		   operatorStr = operator.pop()
		   operand2 = operands.pop()
		   operand1 = operands.pop()
		   combiOperand = operatorStr+operand1+operand2
		   operands.push( combiOperand )
	  }
	  prefix = operands.pop()
   }
'''

def infix2prefix(exp):
    operators = "+-^%*/()"
    operand_st = []
    operator_st = []
    precedence = {
        '(':0,
        '^':30,
        '*':20,
        '/':20,
        '%':20,
        '+':10,
        '-':10
    }

    for infixInd in range(len(exp)):
        use = exp[infixInd]
        if use==' ':
            continue
        if use not in operators:
            operand_st.append(use)
        elif len(operator_st)==0 or use=='(':
            operator_st.append(use)
        elif use==')':
            while operator_st[-1] != '(':
                    operatorStr = operator_st.pop()
                    operand2 = operand_st.pop()
                    operand1 = operand_st.pop()
                    combiOperand = operatorStr+operand1+operand2
                    operand_st.append( combiOperand )		
            operator_st.pop()
        else:
            if precedence[use]>precedence[operator_st[-1]]:
                operator_st.append(use)
            else:
                while len(operator_st)!=0 and operator_st[-1]!='(' and precedence[use]<=precedence[operator_st[-1]]:
                    operatorStr = operator_st.pop()
                    operand2 = operand_st.pop()
                    operand1 = operand_st.pop()
                    combiOperand = operatorStr+operand1+operand2
                    operand_st.append( combiOperand )
                operator_st.append(use)
    while len(operator_st)!=0:
        operatorStr = operator_st.pop()
        operand2 = operand_st.pop()
        operand1 = operand_st.pop()
        combiOperand = operatorStr+operand1+operand2
        operand_st.append( combiOperand )
    prefixExp = "".join(operand_st)
    return prefixExp


             
		   
		
        



def main():
    exp = "a+b*(c^d-e)^(f+g*h)-i"
    print(infix2prefix(exp))

main()