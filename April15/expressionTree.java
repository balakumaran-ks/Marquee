import java.util.*;

class tree_node {
    String exp;
    tree_node left;
    tree_node right;

    tree_node(String exp) {
        this.exp = exp;
        left = null;
        right = null;
    }

    tree_node(char exp) {

        this.exp = Character.toString(exp);
        left = null;
        right = null;
    }
}

class stack_node {
    tree_node data;
    stack_node next;

    stack_node(tree_node val) {
        data = val;
        next = null;
    }

}

class stack {
    stack_node head;

    stack() {
        head = null;
    }

    void push(char el) {
        stack_node nn = new stack_node(new tree_node(el));
        if (head == null) {
            head = nn;
            return;
        }
        nn.next = head;
        head = nn;
    }

    void push(tree_node el) {
        stack_node nn = new stack_node(el);
        if (head == null) {
            head = nn;
            return;
        }
        nn.next = head;
        head = nn;
    }

    tree_node peek() {
        return head.data;
    }

    tree_node pop() {
        tree_node giveBack = head.data;
        head = head.next;
        return giveBack;
    }

    boolean isEmpty() {
        return head == null;
    }
}

class exp_tree {
    String infix;
    String prefix;
    String postfix;
    tree_node root;

    exp_tree(String exp) {
        infix = exp;
        postfix = findPostfix(exp);
        prefix = findPrefix(exp);
        constructTreeFromPrefix();
    }

    String inFix() {
        return this.infix;
    }

    String postFix() {
        return this.postfix;
    }

    String preFix() {
        return this.prefix;
    }

    static boolean isChild(tree_node node) {
        return (isOperator(node) == false && (node.left == null && node.right == null));
    }

    static boolean isOperator(tree_node node) {
        Set<Character> op = new HashSet<>();
        op.add('+');
        op.add('-');
        op.add('/');
        op.add('*');
        op.add('^');
        return ((op.contains(node.exp.charAt(0))) && (node.left == null && node.right == null));
    }

    static boolean isSubtree(tree_node node) {
        return node.left != null || node.right != null;
    }

    void constructTreeFromPrefix() {
        String exp = this.prefix; // prefix expression
        int size = exp.length();
        stack st = new stack();
        for (int ind = 0; ind < size; ind++) {
            tree_node atHand = new tree_node(exp.charAt(ind));
            if (!isOperator(atHand)) {
                st.push(atHand);
            } else {
                try {
                    tree_node right = st.pop();
                    tree_node left = st.pop();
                    tree_node cen = st.pop();
                    cen.left = left;
                    cen.right = right;
                    if (st.isEmpty() || !isSubtree(st.peek())) {
                        st.push(cen);
                        st.push(atHand);
                    } else {
                        tree_node another = st.pop();
                        atHand.left = another;
                        atHand.right = cen;
                        st.push(atHand);
                    }
                } catch (NullPointerException e) {
                    st.push(atHand);
                }
            }
        }
        this.root = st.pop();
    }

    

    static String findPrefix(String expression) {
        StringBuilder exp = new StringBuilder(expression);
        exp.reverse();
        // Swap ( and ) after reversing
        for (int i = 0; i < exp.length(); i++) {
            if (exp.charAt(i) == '(')
                exp.setCharAt(i, ')');
            else if (exp.charAt(i) == ')')
                exp.setCharAt(i, '(');
        }
        String postfix = findPostfix(exp.toString());
        return new StringBuilder(postfix).reverse().toString();
    }

    static String findPostfix(String expression) {
        String exp = expression;

        Set<Character> operators = new HashSet<>();
        operators.add('+');
        operators.add('-');
        operators.add('/');
        operators.add('*');
        operators.add('^');

        Map<Character, Integer> precedence = new HashMap<>();
        precedence.put('^', 3);
        precedence.put('/', 2);
        precedence.put('*', 2);
        precedence.put('+', 1);
        precedence.put('-', 1);

        Stack<Character> opStack = new Stack<>();

        StringBuilder res = new StringBuilder(); // result

        for (char ch : exp.toCharArray()) {

            if (ch == '(') {
                opStack.add(ch);
            } else if (ch == ')') {
                while (opStack.size() != 0 && opStack.peek() != '(') {
                    res.append(opStack.pop());
                }
                if (opStack.size() != 0)
                    opStack.pop(); // remove '('
            } else if (!operators.contains(ch)) {
                res.append(ch);
            } else {
                while (opStack.size() != 0 && opStack.peek() != '('
                        && precedence.get(opStack.peek()) >= precedence.get(ch)) {
                    res.append(opStack.pop());
                }
                opStack.add(ch);
            }
        }
        while (opStack.size() != 0)
            res.append(opStack.pop());

        return res.toString();
    }
}

public class expressionTree {
    public static void main(String[] args) {
        String expression = "(((3+6)*(2+8))*((8/2)*(3^5)))";
        exp_tree tree = new exp_tree(expression);
        System.out.println(tree.inFix());
        System.out.println(tree.preFix());
        System.out.println(tree.postFix());
        System.out.println(tree.inorder());
    }
}
