public class Main
{
    public static void main(String[] args)
    {
        // ======================
        // Question 1
        // Recursive Insertion
        // ======================

        System.out.println("Question 1:");

        LinkedList list1 = new LinkedList();

        list1.insertLast(3);
        list1.insertLast(5);
        list1.insertLast(9);
        list1.insertLast(1);

        list1.display();

        list1.insertRecursion(7, 3);

        list1.display();


        // ======================
        // Question 2
        // Remove Duplicates
        // ======================

        System.out.println("\n Question 2:");

        LinkedList list2 = new LinkedList();

        list2.insertLast(1);
        list2.insertLast(1);
        list2.insertLast(2);
        list2.insertLast(3);
        list2.insertLast(3);
        list2.insertLast(3);

        list2.display();

        list2.duplicates();

        list2.display();


        // ======================
        // Question 3
        // Merge Sorted Lists
        // ======================

        System.out.println("\nQuestion 3:");

        LinkedList first = new LinkedList();
        LinkedList second = new LinkedList();

        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);

        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(9);
        second.insertLast(14);

        first.display();
        second.display();

        //You are calling merge using the LinkedList class and as we know that merge() will return a LinkedList ans so.
        LinkedList ans = LinkedList.merge(first, second);

        ans.display();


        // ======================
        // Question 4
        // Cycle Detection
        // ======================
        System.out.println("\nQuestion 4:");

        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n5 = new ListNode(5);
        ListNode n6 = new ListNode(6);
        ListNode n7 = new ListNode(7);
        ListNode n8 = new ListNode(8);
        ListNode n9 = new ListNode(9);
        ListNode n10 = new ListNode(10);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = n8;
        n8.next = n9;
        n9.next = n10;

        // Creating a cycle
        n10.next = n4;

        LinkedList obj = new LinkedList();

        //So see here:The obj object has nothing to do with the logic of hasCycle(). It is only needed because the method is currently non-static. If hasCycle() were static, I could call it using the class name itself.
        System.out.println(obj.hasCycle(n1)); //Passing first node n1 as it is the head right so.
    


        // ======================
        // Question 5
        // Length of Cycle
        // ======================

        System.out.println("\nQuestion 5:");

        System.out.println(obj.lengthCycle(n1));
    }
}