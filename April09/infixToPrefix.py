'''
exp -> input
precedence table -> comparation
2 stack - > operator , operand
temp -> to create prefix expressions
res -> to store final result
'''
#expression input
exp = "a+b*(c^d-e)^(f+g*h)-i"   #exp o/p: #!   -+a*b^-^cde+f*ghi

#! final result
result = ""

#?precedence table
precedence = {
    '^':3,
    '*':2,
    '/':2,
    '+':1,
    '-':1
}

operators = "+-*^/"

#? 2 stacks
operator_stack = []
operand_stack = []


for idx in range(len(exp)):
    if exp[idx]=='(':
        pass
    elif exp[idx] in operators:
        if len(operator_stack)==0:
            operator_stack.append(exp[idx])
        elif exp[idx]=='(':
            operator_stack.append(exp[idx])
        else:
            if exp[idx]==')':
                while operator_stack[-1]!='(':
                    op = operator_stack.pop()
                    oper1 = operand_stack.pop()
                    oper2 = operand_stack.pop()
                    temp = op + oper2 + oper1
                    operand_stack.append(temp)
                operator_stack.pop() #to clear (
            elif operator_stack[-1]=='(':
                operator_stack.append(exp[idx])
            elif precedence[operator_stack[-1]]<=precedence[exp[idx]]:
                operator_stack.append(exp[idx])
            else:
                while precedence[operator_stack[-1]]<precedence[exp[idx]]:
                        op = operator_stack.pop()
                        oper1 = operand_stack.pop()
                        oper2 = operand_stack.pop()
                        temp = op + oper2 + oper1
                        operand_stack.append(temp)
                        if len(operator_stack)==0:
                            break
                operator_stack.append(exp[idx])

    else:
        operand_stack.append(exp[idx])
    print("-"*60)
    print(exp[idx])
    print(operator_stack)
    print(operand_stack)
    print("-"*60)

while len(operator_stack)!=0:
    op = operator_stack.pop()
    oper1 = operand_stack.pop()
    oper2 = operand_stack.pop()
    temp = op + oper2 + oper1
    operand_stack.append(temp)

print(operator_stack)
print(operand_stack)