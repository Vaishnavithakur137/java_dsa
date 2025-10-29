package DSA.stack;

import java.util.Stack;

public class q1 {
    //push at botttom
    public static void pushAtBottom(int data, Stack<Integer> newStack){
        if(newStack.isEmpty()){
            newStack.push(data);
            return;
        }
        int top = newStack.pop();
        pushAtBottom(data, newStack);
        newStack.push(top);
    }
    public static void main(String args[]){
        Stack<Integer> newStack = new Stack<>();
        newStack.push(1);
        newStack.push(2);
        newStack.push(3);
        newStack.push(4);

        pushAtBottom(5, newStack);

        while(! newStack.isEmpty()){
            System.out.println(newStack.peek());
            newStack.pop();
        }

    }
    
}
