//Question 11 : Linked List Reversal Iterative
public class ReverseLinkedList
{
    private Node head;

    public void insertLast(int val)
    {
        Node node = new Node(val);

        if(head == null)
        {
            head = node;
            return;
        }

        Node temp = head;

        while(temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = node;
    }

    // Question 11: Iterative Reversal
    public Node reverseIt()
    {
        if(head == null)
        {
            return null;
        }

        Node prev = null;
        Node present = head;
        Node next = present.next;

        while(present != null)
        {
            present.next = prev;
            prev = present;
            present = next;

            if(next != null)
            {
                next = next.next;
            }
        }

        head = prev;
        return prev;
    }

    public void display()
    {
        Node temp = head;

        while(temp != null)
        {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }

        System.out.println("END");
    }

    private class Node
    {
        int value;
        Node next;

        Node(int value)
        {
            this.value = value;
        }
    }

    public static void main(String[] args)
    {
        ReverseLinkedList list = new ReverseLinkedList();

        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(3);
        list.insertLast(4);
        list.insertLast(5);

        System.out.println("Before Reverse:");
        list.display();

        list.reverseIt();

        System.out.println("After Reverse:");
        list.display();
    }
}


/*
Doubt:

Node already has a field named 'next':

class Node
{
    int value;
    Node next;
}

Then how can we again write:

Node next = present.next;

Explanation:

The 'next' inside the Node class is a field (instance variable) that belongs to every Node object.

The 'next' inside the reverse() method is a local variable of the method.

They are different variables that exist in different scopes.

Example:

Node present = head;
Node next = present.next;

Here, present.next accesses the 'next' field of the present node and returns a reference to the next node.

That reference is then stored in the local variable named 'next'.

So we are not creating another field inside the Node object. We are simply creating a local variable that temporarily stores the reference returned by present.next.

The names happen to be the same, but Java can distinguish them because one is a field of a Node object and the other is a local variable inside a method.
*/