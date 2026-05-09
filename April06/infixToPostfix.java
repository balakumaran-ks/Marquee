import java.util.*;

public class infixToPostfix{
    public static void main(String[] args){
        Scanner kbrd = new Scanner(System.in);

        String exp = kbrd.nextLine(); //input
        kbrd.close();

        Set<Character> operators = new HashSet<>();
        operators.add('+');
        operators.add('-');
        operators.add('/');
        operators.add('*');
        operators.add('^');

        Map<Character , Integer> precedence = new HashMap<>();
        precedence.put('^',3);
        precedence.put('/',2);
        precedence.put( '*',2);
        precedence.put('+',1);
        precedence.put('-',1);

        Stack<Character> opStack = new Stack<>();

        StringBuilder res = new StringBuilder(); //result

        for(char ch:exp.toCharArray()){

            if(ch=='('){
                opStack.add(ch);
            }
            else if(ch==')'){
                while(opStack.size()!=0 && opStack.peek()!='('){
                    res.append(opStack.pop());
                }
                if(opStack.size()!=0) opStack.pop(); // remove '('
            }
            else if(!operators.contains(ch)){
                res.append(ch);
            }
            else{
                while(opStack.size()!=0 && opStack.peek()!='(' && precedence.get(opStack.peek())>=precedence.get(ch)){
                    res.append(opStack.pop());
                }
                opStack.add(ch);
            }
        }
        while(opStack.size()!=0)res.append(opStack.pop());

        System.out.print(res);

    }
}