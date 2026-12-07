package dsa_love.collectionFramework;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class cf2 {
    // lec 24
    // queue - FIFO
    // queue - parent interface
    // children -> 3 classes -> arrayDeque , LinkedList , PriorityQueue(min heap)
    // if we do not provide any comparator -> default natural sorting -> min heap

    public static void main(String[] args) {

        // 1. QUEUE - linked list implemntation
        Queue<Integer> q = new LinkedList<>();
        // add or offer
        // add - if succesful returns true and if not throws exception
        // offer - if succesful return true and if not returns false

        q.add(1);
        q.add(3);
        q.add(5);
        q.add(7);
        q.offer(9);
        System.out.println(q);

        // element - head of the queue - throws exception if queue is empty
        System.out.println(q.element());

        // peek - head of the queue - returns null if queue is empty
        System.out.println(q.peek());
        System.out.println(q);

        // remove - returns head of queue and remove it - throws exception if queue is
        // empty
        System.out.println(q.remove());

        // poll - returns head of queue and remove it - returns null if queue is empty
        System.out.println(q.poll());

        System.out.println(q);

        // size()
        System.out.println(q.size());

        // isEmpty()
        System.out.println(q.isEmpty());

        // contains()
        System.out.println(q.contains(1));

        // in queue addition and removal is only posiible from front
        // in deque we can do both add and remove from front and back
        Deque<Integer> dq = new LinkedList<>();
        dq.add(10);
        System.out.println(dq);
        dq.addFirst(1);
        dq.addLast(2);
        System.out.println(dq);
        dq.removeFirst();
        dq.removeLast();
        dq.peekFirst();
        dq.peekLast();
        System.out.println(dq);

        // 2. queue - using array dequeue
        // Queue<Integer> q2 = new ArrayDeque<>();
        // we can create both queue and deque using array dequeue

        Deque<Integer> q2 = new ArrayDeque<>();
        q2.add(1);
        q2.add(3);
        q2.add(5);
        q2.add(7);
        q2.offer(9);
        System.out.println(q2);

        // element - head of the queue - throws exception if queue is empty
        System.out.println(q2.element());

        // peek - head of the queue - returns null if queue is empty
        System.out.println(q2.peek());
        System.out.println(q2);

        // remove - returns head of queue and remove it - throws exception if queue
        // isempty
        System.out.println(q2.remove());

        // poll - returns head of queue and remove it - returns null if queue is empty
        System.out.println(q2.poll());

        System.out.println(q2);

        // size()
        System.out.println(q2.size());

        // isEmpty()
        System.out.println(q2.isEmpty());

        // contains()
        System.out.println(q2.contains(1));

        q2.addFirst(23);
        q2.addLast(43);
        System.out.println(q2);

        // we can create stack from ArrayDeque
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(3);
        stack.push(5);
        stack.push(7);
        stack.push(9);
        System.out.println(stack);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack);

        System.out.println(stack.peek());

        System.out.println(stack.size());
        System.out.println(stack.isEmpty());
        System.out.println(stack.contains(1));
        System.out.println(stack);

        // 3. queue using priority queue
        // in priority queue elements are arranged in sorted order
        // by default it is min heap
        // Queue<Integer> pq = new PriorityQueue<>();

        // to convert minheap to max heap
        Queue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // Queue<Integer> pq = new PriorityQueue<>((a, b) -> b-a);

        pq.add(5);
        pq.add(4);
        pq.add(6);
        pq.add(1);
        pq.offer(0);
        System.out.println(pq);

        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);

        System.out.println(pq.peek());

        System.out.println("size is : " + pq.size());
        System.out.println("is empty ? : " + pq.isEmpty());
        System.out.println(pq.contains(1));

    }

}
