class qnode:
    def __init__(self, wait):
        self.waiting = wait
        self.q_next = None


class queue:
    def __init__(self):
        self.first = None
        self.last = None

    def enq(self, keep):
        qnn = qnode(keep)
        if self.first is None:
            self.first = qnn
            self.last = qnn
        else:
            self.last.q_next = qnn
            self.last = qnn

    def deq(self):
        if self.first is None:
            return None

        give_back = self.first.waiting
        self.first = self.first.q_next
        if self.first is None:
            self.last = None
        return give_back


class btNode:
    def __init__(self, val):
        self.data = val
        self.left = None
        self.right = None


class bt:
    def __init__(self, data):
        self.root = None
        if not data:
            return

        q = queue()
        pi = 0 #? parent index
        btnn = btNode(data[0])
        self.root = btnn
        q.enq(btnn)

        while True:
            proc = q.deq()
            if proc is None:
                break

            leftIndex = pi * 2 + 1
            if leftIndex < len(data):
                btnn = btNode(data[leftIndex])
                proc.left = btnn
                q.enq(btnn)
            else:
                break

            rightIndex = pi * 2 + 2
            if rightIndex < len(data):
                btnn = btNode(data[rightIndex])
                proc.right = btnn
                q.enq(btnn)
            else:
                break

            pi += 1

    def inOrder(self):
        self.inOrder_helper(self.root)

    def inOrder_helper(self, proc):
        if proc is None:
            return
        self.inOrder_helper(proc.left)
        print(proc.data, end=" ")
        self.inOrder_helper(proc.right)

    def printAllPaths(self):
        def papHelper(proc,path):
            path.append(proc.data)
            if proc.left is None and proc.right is None:
                print(path)
                path.pop()
                return
            if proc.left is not None:
                papHelper(proc.left,path)
                
            if proc.right is not None:
                papHelper(proc.right,path)
            path.pop()
        path = []
        papHelper(self.root,path)

    


if __name__ == "__main__":
    import random

    try:
        noe = int(input("Enter number of elements: ").strip())
    except ValueError:
        print("Invalid number of elements.")
        raise

    data = [num for num in range(1,noe+1)]
    tree1 = bt(data)
    tree1.printAllPaths()
    print()

