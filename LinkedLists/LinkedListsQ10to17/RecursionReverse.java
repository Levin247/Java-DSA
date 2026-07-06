import Questions11to17.ListNode;

public class RecursionReverse
{
    private Node head;
    private Node tail;

    public void insertLast(int val)
    {
        Node node = new Node(val);

        if(head == null)
        {
            head = node;
            tail = node;
            return;
        }

        tail.next = node;
        tail = node;
    }

    public void reverse()
    {
        if(head == null)
        {
            return;
        }

        reverse(head);
    }

    //Question 10: Reverse a Linked List Iterative
    private void reverse(Node node)
    {
        // Base Case
        if(node == tail)
        {
            head = tail;
            return;
        }

        reverse(node.next);

        tail.next = node;
        tail = node;
        tail.next = null;
    }


    //Question 11: Iterative Question to do in-place reversal of LinkedList
    public void ReverseIt()
    {

        if(head == null)
        {
            return;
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
        return prev;
    }





    //Question 12: Reverse Linked List II
    public ListNode reverseBetween(ListNode head , int left , int right)
    {
        if(left == right)
        {
            return head;
        }

        //Skip the first left-1 nodes.
        ListNode current  = head;
        ListNode prev = null;

        for(int i = 0; current != null && i < left -1; i++ )
        {
            prev = current;
            current = current.next;

        }

        ListNode last = prev;
        ListNpde newEnd = current;

        //Reverse between left and right
        ListNode next = current.next;
        for(int i = 0; current !=null  i < right - left +1; i++)
        {
            current.next = prev;
            prev = current;
            current = next;
            if(next != null)
            {
                next = next.next;
            }
        }

        if(last != null)
        {
            last.next = prev;
        }
        else
        {
            head = prev;
        }

        newEnd.next = current;
        return head;
    }


    //Question 13: Palindrome Linked List
    public boolean isPalindrome(ListNode head)
    {
        ListNode mid = middleNode(head);
        ListNode headsecondhalf = reverseList(mid);
        ListNode rereverseHead = headsecondhalf;

        //Compare both the halves.
        while(head != null && headsecondhalf != null)
        {
            if(head.val != headsecondhalf.val)
            {
                break;
            }
            head = head.next;
            headsecondhalf = headsecondhalf.next;
        }
        reverseList(rereverseHead);
        return head == null || headsecondhalf == null;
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
}