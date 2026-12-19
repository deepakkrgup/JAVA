package PriorityQueue;
import java.util.*;
public class FourthLargest {
    public static void main(String args[])
    {
        int [] arr = {50, 20, 10, 40, 25, 35, 60, 45};
        int k = 4;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int x:arr)
        {
            pq.offer(x);
            if(pq.size()>4)
            {
                pq.poll();
            }
        }

        System.out.println(pq.peek());
    }
}
