package LearnCollectionFramework.Java.Collection.Interface.Queue;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class LearnPriorityQueue {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(60);
        pq.offer(12);  //This will add elements in the array
        pq.offer(36);
        pq.offer(24);
        pq.offer(48);
        System.out.println(pq);

        pq.poll();  // This will delete or remove the element from the queue
        System.out.println(pq);

        System.out.println(pq.peek()); // This will inform or point which element is in 1st queue

//------------------------------------------------------------------------------------//
        Queue<Integer> pqR = new PriorityQueue<>(Comparator.reverseOrder());  // reverse order of element
        pqR.offer(60);
        pqR.offer(12);  //This will add elements in the array
        pqR.offer(36);
        pqR.offer(24);
        pqR.offer(48);
        System.out.println(pqR);

        pqR.poll();  // This will delete or remove the element from the queue
        System.out.println(pqR);

        System.out.println(pqR.peek()); // This will inform or point which element is in 1st queue
    }
}
