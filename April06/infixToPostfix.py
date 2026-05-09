exp = input() #input expression

#precedence of operators
precedence = {
    '^':3,
    '/':2,
    '*':2,
    '+':1,
    '-':1
}

#operators
operators = ['^','*','/','+','-']

#to store final result
res = ""

#operator stack
opStack = []

#iterating through expression
for ele in range(len(exp)):

    if exp[ele]=='(':
        opStack.append(exp[ele])
    
    elif exp[ele]==')':
        while len(opStack)>0 and opStack[-1]!='(':
            res+=opStack.pop()
        if len(opStack)>0:
            opStack.pop()  # remove '('
    
    elif exp[ele] not in operators:
        res+=exp[ele]

    else:
        while len(opStack)>0 and opStack[-1]!='(' and precedence[opStack[-1]]>=precedence[exp[ele]]:
            res+=opStack.pop()
        opStack.append(exp[ele])

while len(opStack)>0:
    res+=opStack.pop()

print(res)
