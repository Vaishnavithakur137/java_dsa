package dsa_love.collectionFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class cf1 {
    public static void main(String[] args) {
        // lec 23
        // JAVA list interface
        // parent -> child
        // collection -> list -> 4 classes -> arraylist & linkedlist & vector & stack
        // can be implemented by concrete classes such as -> arrayllist , linked list ,
        // vector , stack

        // list
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        System.out.println("list 1 is " + list1);
        list1.remove(1);
        System.out.println("after removing index 1 -> " + list1);
        // remove by value not index
        list1.remove(Integer.valueOf(3));
        System.out.println("after removing value 3 -> " + list1);

        List<Integer> list2 = new ArrayList<>();
        list2.add(5);
        list2.add(6);
        list2.add(7);
        list2.add(8);
        System.out.println("list 2 is " + list2);

        list1.addAll(list2);
        System.out.println("list 1 after adding list 2 -> " + list1);

        System.out.println("element at index 0 -> " + list1.get(0));
        System.out.println("size of list 1 -> " + list1.size());
        System.out.println("is list 1 empty? -> " + list1.isEmpty());
        System.out.println("does list 1 contains 1? -> " + list1.contains(1));
        list1.set(5, 100);
        System.out.println("after setting index 5 to 100 -> " + list1);

        System.out.println("iterating using iterator");
        Iterator<Integer> it = list1.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // to array
        System.out.println("to array ");
        Integer arr[] = new Integer[5];
        arr = list1.toArray(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // array list
        // use when random access is required
        // time complexity of add & get & update is O(1)
        // time complexity of remove is O(n)
        // dynamic array grows
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(30);
        list3.add(40);
        list3.add(20);
        list3.add(10);
        System.out.println("list 3 is " + list3);

        // clone
        // ArrayList<Integer> newList = (ArrayList<Integer>) list3.clone();
        // System.out.println("clone list is " + newList);

        // sort
        Collections.sort(list3);
        System.out.println("list 3 after sorting -> " + list3);
        Collections.sort(list3, Collections.reverseOrder());
        System.out.println("list 3 after reverse sorting -> " + list3);

        // ensure capacity - fixed minimum size
        list3.ensureCapacity(100);
        System.out.println("list 3 after ensure capacity -> " + list3.size());

        System.out.println(list3.indexOf(40));
        list3.add(20);
        System.out.println("after adding 20 -> " + list3);
        System.out.println(list3.lastIndexOf(20));

        // linked list
        // doubly linked list
        // prev -> data -> next
        // use when insertion and deletion is required
        // time complexity of add & remove & update is O(1)
        // time complexity of search is O(n)
        LinkedList<Integer> list4 = new LinkedList<>();
        list4.add(9);
        list4.add(10);
        list4.add(11);
        list4.add(12);
        System.out.println("list 4 is " + list4);

        // Linked list as queue deque -
        // addfirst and add last
        list4.addFirst(1);
        list4.addLast(2);
        System.out.println("after adding first and last -> " + list4);
        list4.removeFirst();
        list4.removeLast();
        System.out.println("after removing first and last -> " + list4);

        // poll - return first and remives - similar to pop
        System.out.println(list4.pollFirst());
        System.out.println(list4.pollLast());
        System.out.println("after polling first and last -> " + list4);

        // peek - return head of ll
        System.out.println(list4.peekFirst());
        System.out.println(list4.peekLast());

        // offer - add to ll
        list4.offerFirst(1);
        list4.offerLast(2);
        list4.offer(4); // insert to end
        System.out.println("after offering first and last -> " + list4);

        // vector
        // synchronized
        // all same methods except linked list specifi operation like addfirst add last
        // poll peal offer
        List<Integer> list5 = new Vector<>();
        list5.add(1);
        list5.add(2);
        list5.add(3);
        list5.add(4);
        System.out.println("list 5 is " + list5);

        // stack - LIFO
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println("stack is " + stack);
        System.out.println("pop -> " + stack.pop());
        System.out.println("stack is " + stack);

        // peek - see top element
        System.out.println("peek -> " + stack.peek());

        // search - 1 based indexing from top
        System.out.println("search -> " + stack.search(3));

        // empty
        System.out.println(stack.empty());

    }
}
