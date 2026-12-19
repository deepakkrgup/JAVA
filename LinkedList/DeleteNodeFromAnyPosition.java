package LinkedList;

import java.util.*;

class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = null;
    }

    public static Node insertAtEnd(Node head, int val)
    {
        Node newnode = new Node(val);
        newnode.next = null;

        if(head == null)
        {
            head = newnode;
            return head;
        }

        Node temp = head;

        while(temp.next!=null)
        {
            temp = temp.next;
        }

        temp.next = newnode;
        return head;
    }

    public static void traversal(Node head)
    {
        Node temp = head;

        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static Node deleteNodeAtAnyPos(Node head, int pos)
    {

        if(head == null ||  pos == 0)
        {
            return head;
        }

        if(pos == 1)
        {
            head = head.next;
            return head;
        }

        Node temp = head;

        for(int i=0;i<pos-2 && temp != null;i++)
        {
            temp = temp.next;
        }

        if(temp.next.next == null)
        {
            temp.next = null;
            return head;
        }

        temp.next = temp.next.next;

        return head;
    }
}
public class DeleteNodeFromAnyPosition {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Node head = null;

        int n = 10;

        int value;

        for(int i=0;i<n;i++)
        {
            value = sc.nextInt();
            head = Node.insertAtEnd(head, value);
        }

        Node.traversal(head);

        int pos = sc.nextInt();

        head = Node.deleteNodeAtAnyPos(head, pos);

        Node.traversal(head);
    }
}
