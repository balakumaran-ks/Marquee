// import java.util.Scanner;
// import java.util.Random;

class stack_node {
    tree_node waiting;
    stack_node s_next;

    stack_node(tree_node keep) {
        waiting = keep;
        s_next = null;
    }
}

class stack {
    stack_node top;

    stack() {
        top = null;
    }

    void push(tree_node keep) {
        stack_node nsn = new stack_node(keep);// new stack node
        if (top == null) {
            top = nsn;
        } else {
            nsn.s_next = top;
            top = nsn;
        }
    }

    boolean isEmpty() {
        return (top == null);
    }

    tree_node pop() {
        if (top == null)
            return null;
        tree_node giveBack = top.waiting;
        top = top.s_next;
        return giveBack;
    }

}

class tree_node {
    int data;
    tree_node left;
    tree_node right;

    tree_node(int data) {
        this.data = data;
        left = null;
        right = null;
    }

}

class bst_tree {
    tree_node root;
    int non;

    bst_tree() {
        root = null;
        non = 0;
    }

    void inOrder_iter_asc() {
        stack s = new stack();
        tree_node process;

        process = root;
        // go left
        // pop and process
        // process right
        do {
            while (process != null) {
                s.push(process);
                process = process.left;
            }
            process = s.pop();
            System.out.printf("%d ", process.data);
            process = process.right;
        } while (s.isEmpty() == false || process != null);

    }

    void inOrder_iter_desc() {
        stack s = new stack();
        tree_node process;

        process = root;
        // go left
        // pop and process
        // process right
        do {
            while (process != null) {
                s.push(process);
                process = process.right;
            }
            process = s.pop();
            System.out.printf("%d ", process.data);
            process = process.left;
        } while (s.isEmpty() == false || process != null);

    }

    void inOrder_iter1() {
        stack s = new stack();
        tree_node process;

        process = root;
        s.push(process);
        do {
            while (process != null) {
                process = process.left;
                s.push(process);
            }
            process = s.pop();
            if (process != null) {
                System.out.printf("%d ", process.data);
                process = process.right;
                s.push(process);
                // process=s.pop();
            }
        } while (s.isEmpty() == false);

    }

    void preOrder_iter() {
        tree_node process = root;
        stack s = new stack();
        while (process != null) {
            System.out.printf("%d ", process.data);
            s.push(process);
            process = process.left;
        }
    }

    void addNode(int data) {
        tree_node nn = new tree_node(data);
        // not populated
        if (root == null) {
            root = nn;
            non = 1;
            return;
        }
        tree_node trav;
        tree_node prev;
        prev = null;
        for (trav = root; trav != null; prev = trav, trav = data > trav.data ? trav.right : trav.left)
            ;

        if (data > prev.data)
            prev.right = nn;
        else
            prev.left = nn;
        non++;
    }

}

public class BST {
    public static void main(String[] parameters) {
        int[] arr = { 40, 20, 60, 10, 30, 50, 70, 5, 15, 25, 35, 45, 55, 65, 75 };
        int arr_ind;
        bst_tree tree1 = new bst_tree();
        for (arr_ind = 0; arr_ind < arr.length; arr_ind++)
            tree1.addNode(arr[arr_ind]);

        // tree1.inOrder_iter_asc();
        tree1.preOrder_iter();
        System.out.printf("\n");
        // tree1.inOrder_iter_desc();

    }
}
