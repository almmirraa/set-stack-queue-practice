package queue;

import java.util.LinkedList;
import java.util.Queue;

public class SimpleQueueDemo {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();

        q.add("A");
        q.add("B");
        q.add("C");

        System.out.println("Queue: " + q);

        String first = q.poll(); // removes first
        System.out.println("Removed: " + first);
        System.out.println("After poll: " + q);

        System.out.println("Peek: " + q.peek()); // just looks
    }
}
