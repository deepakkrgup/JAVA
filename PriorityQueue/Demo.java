package PriorityQueue;
import java.util.*;

class Demo
{
    public static void main(String args[])
    {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(20);
        pq.add(10);
        pq.add(30);

        System.out.println(pq);

        System.out.println(pq.poll());  // poll() used to return head and remove from the queue;

        System.out.println(pq);
    }
}