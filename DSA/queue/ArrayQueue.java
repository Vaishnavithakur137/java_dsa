package DSA.queue;

public class ArrayQueue {
    static class Queue{
        static int arr[];
        static int size;
        static int rear = -1;
         

        
        @SuppressWarnings("static-access")
        Queue(int n){
            arr = new int [n];
            this.size = n;
        }
           
        public static boolean isEmpty(){
            return rear == -1;
        }

        //enqueue or add
        public static void add(int data){
            if(rear == size -1){
                System.out.println("full");
                return ;
            }
            rear++;
            arr[rear] = data;
        }

        //dequeue or remove 
        public static int remove(){
            if(isEmpty()){
                System.out.println("empty");
                return -1;
            }
            int front = arr[0];
            for (int i=0; i<rear ; i++){
                arr[i] = arr[i+1];
            }
            rear --;
            return front;
        }

        //peek
        public static int peek(){
            if(isEmpty()){
                System.out.println("empty");
                return -1;
            }
            int front = arr[0];
            return front;
        }

    }

    @SuppressWarnings("static-access")
    public static void main(String args[]){
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);

        while(! q.isEmpty()){
            System.out.print(q.peek()+ " ");
            q.remove();
        }

    }
    
}
