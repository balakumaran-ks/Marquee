
class t_node:
    def __init__(self, ch):
        self.opera_tor_and = ch
        self.left = None
        self.right = None


class stack_tnode:
    def __init__(self, keep):
        self.safe = keep
        self.s_next = None


class stack_tree:
    def __init__(self):
        self.top = None

    def push(self, keep):
        snn = stack_tnode(keep)
        if self.top is None:
            self.top = snn
        else:
            snn.s_next = self.top
            self.top = snn

    def pop(self):
        if self.top is None:
            raise IndexError("pop from empty stack")
        giveBack = self.top.safe
        self.top = self.top.s_next
        return giveBack


class tree:
    def __init__(self, expr):
        procStack = stack_tree()
        for ch in expr:
            if self.isOperand(ch):
                nn = t_node(ch)
                procStack.push(nn)
            else:
                nn = t_node(ch)
                nn.right = procStack.pop()
                nn.left = procStack.pop()
                procStack.push(nn)
        self.root = procStack.pop()

    def isOperand(self, ch):
        return ch.isalnum()



    def solve(self):
        def solve_helper(proc: t_node):
            if proc.opera_tor_and.isdigit():
                return int(proc.opera_tor_and)

            lValue = solve_helper(proc.left)
            rValue = solve_helper(proc.right)
            if proc.opera_tor_and == '+':
                return lValue + rValue
            if proc.opera_tor_and == '-':
                return lValue - rValue
            if proc.opera_tor_and == '*':
                return lValue * rValue
            if proc.opera_tor_and == '/':
                return lValue // rValue
            if proc.opera_tor_and == '%':
                return lValue % rValue
            if proc.opera_tor_and == '^':
                res = 1
                for _ in range(rValue):
                    res *= lValue
                return res
            return 0

        return solve_helper(self.root)


class stack_char:
    def __init__(self):
        self.opers = []

    def push(self, ch):
        self.opers.append(ch)

    def pop(self):
        return self.opers.pop()

    def isEmpty(self):
        return len(self.opers) == 0

    def peek(self):
        return self.opers[-1]


class expr_tree:
    def __init__(self, expr):
        self.inFix_str = str(expr)
        self.postFix_str = self.postFixConverter(expr)

    def inFix(self):
        return self.inFix_str

    def postFix(self):
        return self.postFix_str

    def solve(self):
        po_f_tree = tree(self.postFix_str)
        return po_f_tree.solve()

    def isOperand(self, ch):
        return ch.isalnum()

    def precedence(self, ch):
        if ch in ('*', '/', '%'):
            return 10
        if ch in ('+', '-'):
            return 5
        if ch == '^':
            return 20
        return 0

    def postFixConverter(self, inp):
        stc = stack_char()
        resStr = ""
        for use in inp:
            if self.isOperand(use):
                resStr += use
            elif stc.isEmpty() or use == '(':
                stc.push(use)
            elif use == ')':
                while not stc.isEmpty() and stc.peek() != '(':
                    resStr += stc.pop()
                if not stc.isEmpty():
                    stc.pop()
            else:
                currPrec = self.precedence(use)
                while not stc.isEmpty() and currPrec <= self.precedence(stc.peek()):
                    resStr += stc.pop()
                stc.push(use)

        while not stc.isEmpty():
            resStr += stc.pop()

        return resStr


if __name__ == "__main__":
    expr = "((3+6)*(2+8))*((8/2)*(3^5))"
    expr1 = expr_tree(expr)
    print("Infix:", expr1.inFix())
    print("Postfix:", expr1.postFix())
    print("Result:", expr1.solve())
