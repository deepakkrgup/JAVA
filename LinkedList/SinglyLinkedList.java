package LinkedList;
import java.util.*;

class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        next = null;
    }

    static Node insertAtBegin(Node head, int val)
    {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;

        return head;
    }

    static Node insertAtEnd(Node head, int val)
    {
        Node newNode = new Node(val);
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

        temp.next = newNode;

        return head;
    }

    static void traversal(Node head)
    {
        Node temp = head;

        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
public class SinglyLinkedList {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Node head = null;

        System.out.println("Type 1 for insertAtBegin or Type 2 for insertAtEnd");
        int type = sc.nextInt();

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
        else
        {
            System.out.println("No mood");
        }

        Node.traversal(head);
    }
}
