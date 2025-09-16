package LearnCollectionFramework.Java.Collection.Interface.Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class LearnArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> adq = new ArrayDeque<>();
        // Element in the queue can be added from both beginning or end of queue.
        // Can peek/poll from both sides
        adq.offer(23);  //offer and add both add the element
        adq.addFirst(12);
        adq.addLast(30);
        adq.offer(36);

        System.out.println(adq);

        System.out.println(adq.peek());
        System.out.println(adq.peekFirst());
        System.out.println(adq.peekLast());

        System.out.println(adq.poll());
        System.out.println("Queue: " + adq);

        System.out.println(adq.pollFirst());
        System.out.println("Queue: " + adq);

        System.out.println(adq.pollLast());
        System.out.println("Queue: " + adq);
    }



}
