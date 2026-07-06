public class PalindromeLinkedList
{
    public boolean isPalindrome(ListNode head)
    {
        ListNode mid = middleNode(head);

        ListNode headSecondHalf = reverseList(mid);
        ListNode reReverseHead = headSecondHalf;

        // Compare both halves
        while(head != null && headSecondHalf != null)
        {
            if(head.val != headSecondHalf.val)
            {
                break;
            }

            head = head.next;
            headSecondHalf = headSecondHalf.next;
        }

        // Restore original list
        reverseList(reReverseHead);

        return head == null || headSecondHalf == null;
    }

    public ListNode middleNode(ListNode head)
    {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public ListNode reverseList(ListNode head)
    {
        ListNode prev = null;
        ListNode present = head;

        while(present != null)
        {
            ListNode next = present.next;

            present.next = prev;
            prev = present;
            present = next;
        }

        return prev;
    }

    public static void main(String[] args)
    {
        PalindromeLinkedList obj = new PalindromeLinkedList();

        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(2);
        ListNode n5 = new ListNode(1);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        System.out.println("Linked List:");
        display(n1);

        System.out.println("\nIs Palindrome?");
        System.out.println(obj.isPalindrome(n1));

        System.out.println("\nLinked List After Check:");
        display(n1);
    }

    public static void display(ListNode head)
    {
        ListNode temp = head;

        while(temp != null)
        {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("END");
    }
}

class ListNode
{
    int val;
    ListNode next;

    ListNode(int val)
    {
        this.val = val;
    }

    ListNode(int val, ListNode next)
    {
        this.val = val;
        this.next = next;
    }
}