package DSA.queue;

public class ArrayCircularQueue {
    static class Queue{
        static int arr[];
        static int size;
        static int rear = -1;
        static int front = -1;
         

        
        @SuppressWarnings("static-access")
        Queue(int n){
            arr = new int [n];
            this.size = n;
        }
           
        public static boolean isEmpty(){
            return rear == -1 && front == -1;
        }

        public static boolean isFull(){
            return (rear +1) % size == front;
        }

        //enqueue or add
        public static void add(int data){
            if(isFull()){
                System.out.println("full");
                return ;
            }
            //add first element 
            if(front ==-1){
                front = 0;
            }
            rear = (rear +1) % size;
            arr[rear] = data;
        }

        //dequeue or remove 
        public static int remove(){
            if(isEmpty()){
                System.out.println("empty");
                return -1;
            }
            int result = arr[front];
            //single element
            if(rear == front ){
                rear = front = -1;
            }else{
                front = (front +1) % size;
            }
            return result;
        }

        //peek
        public static int peek(){
            if(isEmpty()){
                System.out.println("empty");
                return -1;
            }
            
            return arr[front];
        }

    }

    @SuppressWarnings("static-access")
    public static void main(String args[]){
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q.remove());
        q.add(6);
        System.out.println(q.remove());
        q.add(7);

        while(! q.isEmpty()){
            System.out.print(q.peek()+ " ");
            q.remove();
        }

    }
    
}



    

