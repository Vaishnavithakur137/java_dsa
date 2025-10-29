package DSA;

public class ll_reverse {
    Node head;
    class Node {
        String data;  // take data
        Node next;    // next node 
    
        Node(String data){
            this.data = data;
            this.next = null; // next node is always null
        }
    }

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


    public void reverseIterate(){
        if (head == null || head.next == null ){
            return;
        }

        Node prevNode = head ;
        Node currNode = head.next;
        while(currNode != null){
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            // update 
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }

    public Node reverseRecursive(Node head){
        if (head == null || head.next == null ){
            return head;
        }

        Node newHead =  reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;



    }
    public static void main(String[] args) {
        ll_reverse list = new ll_reverse();
        list.addLast("1");
        list.addLast("2");
        list.addLast("3");
        list.addLast("4");
        list.printList();

        

        list.head  = list.reverseRecursive(list.head);
        list.printList();


        
    }
    
}
