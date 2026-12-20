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

    public static Node insertAtPos(Node head, int val, int pos)
    {
        Node newnode = new Node(val);

        if(head == null)
        {
            if(pos == 1)
            {
                newnode.next = null;
                head = newnode;
                return head;
            }
            else
            {
                return head;
            }
        }

        if(pos == 1)
        {
            newnode.next = head;
            head = newnode;
            return head;
        }

        Node temp = head;

        for(int i=0;i<pos-2;i++)
        {
            temp = temp.next;
        }

        if(temp.next == null)
        {
            temp.next = newnode;
            return head;
        }

        newnode.next = temp.next;
        temp.next = newnode;
        return head;

    }
}
public class InsertAtAnyPosition {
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

        int key = sc.nextInt();
        int pos = sc.nextInt();

        head = Node.insertAtPos(head, key, pos);

        Node.traversal(head);
    }
}
