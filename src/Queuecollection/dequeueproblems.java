package Queuecollection;

import java.util.PriorityQueue;
import java.util.Queue;

public class dequeueproblems {
    public static void main(String[] args) {
        Queue<Integer> q=new PriorityQueue<>();
        q.offer(100);
        q.offer(56);
        q.offer(78);
        System.out.println(q);
        System.out.println(q.peek());
        System.out.println(q.poll());
        System.out.println(q);
        System.out.println(q.size());

    }
}
