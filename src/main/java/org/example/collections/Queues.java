package org.example.collections;

import java.util.Queue;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Comparator;


public class Queues {
    static void queues(){
        // ------ QUEUE / DEQUEUE - Processing Order ----------
        System.out.println("== Queue / Dequeue");

        Queue<String> q = new ArrayDeque<>(); // FIFO
        q.offer("First"); q.offer("Second"); q.offer("Third");
        System.out.println("Peek: "+q.peek());
        System.out.println("Poll: "+q.poll());
        System.out.println("Queue: "+q);

        System.out.println("*********************");
        Deque<String> stack = new ArrayDeque<>(); //LIFO
        stack.push("a"); stack.push("b"); stack.push("c");
        System.out.println("Deque / Stack: "+stack.peek());
        System.out.println("Deque / Stack: "+stack.poll());
        System.out.println("Deque / Stack: "+stack);

        System.out.println("*********************");
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.addAll(List.of(5,2,1));
        System.out.println("Priority Queue: "+priorityQueue);
        System.out.println(priorityQueue.poll()+ " , "+priorityQueue.poll()+ " , "+priorityQueue.poll());

        System.out.println("*********************");
        PriorityQueue reverseOrder = new PriorityQueue<>(Comparator.reverseOrder());
        reverseOrder.addAll(List.of(5,2,1));
        System.out.println("Max first : "+reverseOrder.poll());
        System.out.println("Empty Poll: "+ new PriorityQueue<>().poll());
    }

    public static void main(String[] args){
        queues();
    }
}
