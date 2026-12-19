package LinkedList;

import java.util.*;
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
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
            System.out.print(temp.data+" ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static Node reverseLinkedList(Node head)
    {
        Node prev = null;
        Node next = null;
        Node current = head;

        while(current != null)
        {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }
}
public class ReverseLinkedList
{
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

        head = Node.reverseLinkedList(head);

        Node.traversal(head);
    }
}