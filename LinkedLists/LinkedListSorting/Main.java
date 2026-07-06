import Questions11to17.ListNode;

public class Main
{
    public static void main(String[] args)
    {
        ListNode head = new ListNode(4);
        head.next = new ListNode(2);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(7);
        head.next.next.next.next.next = new ListNode(5);

        System.out.println("Before Sorting:");
        display(head);

        MergeSort ms = new MergeSort();
        head = ms.sortList(head);


        System.out.println("After Sorting:");
        display(head);

        
        LinkedList list = new LinkedList();

        list.insertLast(4);
        list.insertLast(2);
        list.insertLast(1);
        list.insertLast(3);
        list.insertLast(7);
        list.insertLast(5);

        System.out.println("Before Sorting:");
        list.display();

        list.bubbleSort();

        System.out.println("After Sorting:");
        list.display();
    }

    static void display(ListNode head)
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