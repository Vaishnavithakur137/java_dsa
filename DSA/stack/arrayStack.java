package DSA.stack;

public class arrayStack {
    
        static class Stack{
            // creating array 
            static int top = 0;
            static int size = 10;
            static int arr[] = new int[size];
            // check emptiness
            public static boolean isEmpty(){
                return top == 0;
            }

            //chack full
            public static boolean isFull(){
                return top == size ;
            }

            // push 
            public static void push(int data){
                if (isFull()){
                    return;
                }
                top = top +1;
                arr[top] = data;
                System.out.println("number inserted "+ data);
            }

            // pop 
            public static int pop(){
                if(isEmpty()){
                    return -1;
                }
                top = top -1;
                System.out.println("popped");
                return arr[top];
                
                
            }
    
            //peek
            public static int peek(){
                if(isEmpty()){
                    return -1;
                }
                return arr[top];
                
            }
    
        }
        @SuppressWarnings("static-access")
        public static void main(String args[]){
            Stack newStack = new Stack();
            newStack.push(1);
            newStack.push(2);
            newStack.push(3);
            newStack.push(4);
    
            // while(! newStack.isEmpty()){
            //     System.out.println(newStack.peek());
            //     newStack.pop();
            // }

            newStack.pop();
            newStack.pop();
            while(! newStack.isEmpty()){
                System.out.print(newStack.peek());
                newStack.pop();
            }
        }
    
    
}
