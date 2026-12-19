package LinkedList;

import java.util.*;

class Node
{
    int data;
    Node prev;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.prev = null;
        this.next = null;
    }

    static Node insertAtBegin(Node head, int val)
    {
        Node newNode = new Node(val);
        newNode.next = head;
        newNode.prev = null;
        if(head == null)
        {
            head = newNode;

            return head;
        }

        head.prev = newNode;
        head = newNode;

        return head;
    }

    static Node insertAtEnd(Node head, int val)
    {
        Node newNode = new Node(val);
        newNode.prev = null;
        newNode.next = null;

        if(head == null)
        {
            head = newNode;
            return head;
        }

        Node temp = head;

        while(temp.next!=null)
        {
            temp = temp.next;
        }

        newNode.prev = temp;
        temp.next = newNode;

        return head;
    }

    static void traversal(Node head)
    {
        Node temp = head;

        System.out.print("NULL-><-");
        while(temp!=null)
        {
            System.out.print(temp.data+"-><-");
            temp = temp.next;
        }

        System.out.print("NULL");
    }
}
public class DoublyLinkedList {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("for insertAtBegin type 1 and for insertAtEnd type 2 : ");

        int type = sc.nextInt();

        Node head = null;

        int n = 10;

        int value;

        if(type == 1)
        {
            for(int i=0;i<n;i++)
            {
                value = sc.nextInt();
                head = Node.insertAtBegin(head, value);
            }
        }
        else if(type == 2)
        {
            for(int i=0;i<n;i++)
            {
                value = sc.nextInt();
                head = Node.insertAtEnd(head, value);
            }
        }

        Node.traversal(head);

        //System.out.println(head.next.next.prev.data);
    }
    
}
