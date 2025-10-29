package DSA.stack;

import java.util.Stack;

public class CFStack {
    public static void main(String args[]){
        Stack<Integer> newStack = new Stack<>();
        newStack.push(1);
        newStack.push(2);
        newStack.push(3);
        newStack.push(4);

        while(! newStack.isEmpty()){
            System.out.println(newStack.peek());
            newStack.pop();
        }
    }
    
}
