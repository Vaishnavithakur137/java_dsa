package DSA.stack;

import java.util.ArrayList;

public class arrayListStack {
    static class Stack {
        static ArrayList<Integer> list = new ArrayList<>();
        public static boolean isEmpty(){
           return list.size() == 0;
        }

        // push 
        public void push(int data){
            list.add(data);
        }

        //pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }

        //peek
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            return top;
        }


    }
    @SuppressWarnings("static-access")
    public static void main(String args[]){
        Stack newStack = new Stack();
        newStack.push(1);
        newStack.push(2);
        newStack.push(3);
        newStack.push(4);

        while(! Stack.isEmpty()){
            System.out.println(newStack.peek());
            newStack.pop();
        }
    }
    
}
