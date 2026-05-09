# s = '3[a2[c]]'
s = input("Enter expression : ")
stack = []
        
for char in s:
    if char != ']':
        stack.append(char)
    else:
        temp_str = ""
        while stack and stack[-1] != '[':
            temp_str = stack.pop() + temp_str
        
        stack.pop()
        
        num_str = ""
        while stack and stack[-1].isdigit():
            num_str = stack.pop() + num_str
        
        stack.append(temp_str * int(num_str))

print("".join(stack))
