package DSA.stack;

public class LLStack {
    // node class
    static class Node {
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            next = null;
        }
    }
    //stack class
    static class Stack{
        public static Node head;
        //check ll is null or not
        public static boolean isEmpty(){
            return head == null;
        }

        // push
        public static void push(int data){
            Node newNode = new Node(data);

            if (isEmpty()){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        //peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }

            return head.data;
        }

    }

    @SuppressWarnings("static-access")
    public static void main(String args[]){
        Stack newStack = new Stack();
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
