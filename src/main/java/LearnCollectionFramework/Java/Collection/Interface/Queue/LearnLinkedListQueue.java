package LearnCollectionFramework.Java.Collection.Interface.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class LearnLinkedListQueue {
    public static void main(String[] args) {
        // Queue 1st in 1st out
        // line of people in ticket counter

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(12);  //This will add elements in the array
        queue.offer(24);
        queue.offer(36);
        queue.offer(48);
        queue.offer(60);


        System.out.println(queue);
        System.out.println(queue.peek());  //This will verify or check which element is at 1st
        System.out.println(queue.poll()); // This will remove the 1st element from the array
        System.out.println(queue);

    }
}
