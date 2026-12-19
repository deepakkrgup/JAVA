package Collections;
import java.util.*;
public class QueueOpr {
    public static void traverse(Queue<Integer> q)
    {
        //Queue<Integer> newq = new LinkedList<>();

        int n = q.size();

        for(int i=0;i<n;i++)
        {
            System.out.print(q.peek()+" ");
            q.offer(q.peek());
            q.poll();
        }

        System.out.println();
    }
    public static void main(String args[])
    {
        Queue<Integer> q = new LinkedList<>();

        System.out.println(q.isEmpty());

        q.offer(10); // offer is used to add element;
        q.offer(20);
        q.offer(30);
        q.offer(40);

        traverse(q);

        System.out.println(q.size()); // size() ;- return total number of elements;

        System.out.println(q);

        System.out.println(q.isEmpty());  // isEmpty() check whether it is empty or not.

        System.out.println(q.peek());  // peek() store the first element;

        System.out.println(q.poll());  // poll() removes the first element;

        System.out.println(q);
    }
}
