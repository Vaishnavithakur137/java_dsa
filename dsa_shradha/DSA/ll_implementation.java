package DSA;



public class ll_implementation {
    Node head;
    private int size;
    ll_implementation(){
        this.size = 0;
    }
    //node class 
    class Node {
        String data;  // take data
        Node next;    // next node 
    
        Node(String data){
            this.data = data;
            this.next = null; // next node is always null
            size ++;
        }
    }

    // add - first , last
    // first 
    public void addFirst(String data){
        Node newNode = new Node(data); // creating a node
        if(head == null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
        
    }

    //last 
    public void addLast(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        Node currentNode = head;
        while(currentNode.next != null){
            currentNode = currentNode.next;
        }
        currentNode.next = newNode;
    }

    // print list
    public void printList(){
        if(head == null){
            System.out.println("list is empty");
            return;
        }
        Node currentNode = head;
        while(currentNode != null){
            System.out.print(currentNode.data +"->");
            currentNode = currentNode.next;
        }
        System.out.println("null");
    }

    //delete - first  
    public void deleteFirst(){
        if(head == null){
            System.out.println("the list is empty ");
            return;
        }
        size -- ;
        head = head.next;
    }

    //delete last 
    public void deleteLast(){
        // no node 
        if(head == null){
            System.out.println("the list is empty ");
            return;
        }
        // only one node 
        size --;
        if(head.next == null){
            head = null;
            return;
        }

        Node secondLast = head;
        Node lastNode  = head.next;
        while(lastNode.next != null ){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next = null;
    }

    // size 
    public int getSize(){
        return size;
    }

    public static void main(String args[]){
        ll_implementation list = new ll_implementation();  //create object list
        list.addFirst("a");
        list.addFirst("is");
        list.printList();

        list.addLast("list");
        list.addFirst("This");
        list.printList();

        list.deleteFirst();
        list.deleteLast();
        list.printList();

        System.out.println(list.getSize());

    }
    
}
