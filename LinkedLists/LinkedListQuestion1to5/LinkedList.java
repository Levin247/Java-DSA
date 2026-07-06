import Questions11to17.ListNode;

public class LinkedList
{
    private Node head;
    private Node tail;
    private int size;

    public LinkedList()
    {
        this.size = 0;
    }

    // ======================
    // Question 1
    // Recursive Insertion
    // ======================

    public void insertRecursion(int val , int index)
    {
        //Giving head here as head always points to the first node right.
        //Like we if we modify the LinkedList it's a good practise to return the head as from head we can traverse and find out the chnage made right.
        head = insertRec(val , index , head);
    }

    private Node insertRec(int val , int index , Node node)
    {
        if(index == 0)
        {
            Node temp = new Node(val , node);
            size++;
            return temp;
        }

        node.next = insertRec(val , index - 1 , node.next);

        return node;
    }

    // ======================
    // Question 2
    // Remove Duplicates
    // ======================

    public void duplicates()
    {
        Node node = head;

        while(node.next != null)
        {
            if(node.value == node.next.value)
            {
                node.next = node.next.next;
                size--;
            }
            else
            {
                node = node.next;
            }
        }

        tail = node;
        tail.next = null;
    }

    // ======================
    // Question 3
    // Merge Sorted Lists
    // ======================

    public static LinkedList merge(LinkedList first , LinkedList second)
    {
        Node f = first.head;
        Node s = second.head;

        LinkedList ans = new LinkedList();

        while(f != null && s != null)
        {
            if(f.value < s.value)
            {
                ans.insertLast(f.value);
                f = f.next;
            }
            else
            {
                ans.insertLast(s.value);
                s = s.next;
            }
        }

        while(f != null)
        {
            ans.insertLast(f.value);
            f = f.next;
        }

        while(s != null)
        {
            ans.insertLast(s.value);
            s = s.next;
        }

        return ans;
    }

    // ======================
    // Question 4
    // Cycle Detection
    // ======================

    public boolean hasCycle(ListNode head)
    {
        //Starting fast and slow pointers from the head.
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null)
        {
            //Moving fast ahead by two.
            fast = fast.next.next;
            //Moving slow ahead by one.
            slow = slow.next;

            if(fast == slow)
            {
                return true;
            }
        }

        return false;
    }

    // ======================
    // Question 5
    // Length Of Cycle
    // ======================

    public int lengthCycle(ListNode head)
    {
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow)
            {
                ListNode temp = slow;
                int length = 0;

                do
                {
                    temp = temp.next;
                    length++;
                }
                while(temp != slow);

                return length;
            }
        }

        // 0 will be returned if there is no cycle.
        return 0;
    }





    //Question 6: Linked List Cycle II
    public ListNode Cycle2(ListNode head)
    {
        //Initially length of the cycle is assumed 0.
        int length = 0;

        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow)
            {
                length = lengthCycle(slow);
                break;//Comes out of the while loop.
            }
        }

        //Denotes that cycle doesn't exist in the LinkedList.
        if(length == 0)
        {
            return null;
        }

        //Find the Start Node
        ListNode f = head;
        ListNode s = head;

        //Moving s ahead to the length of the cycle.
        while(length > 0)
        {
            s = s.next;
            length--;
        }

        //Keep moving both forward and they will meet at cycle start.
        while(f != s)
        {
            f = f.next;
            s = s.next;
        }

        return s; // Or return f as they both will point to the same node.
    }





    //Question 7: Happy Number
    public boolean isHappy(int n)
    {
        int slow  = n;
        int fast = n;

        do 
        {
            slow  = findSquare(slow);
            fast = findSquare(findSquare(fast));
        }while(slow != fast);

        if(slow == 1)
        {
            return true;
        }

        return false;

    }

    private int findSquare(int number)
    {
        int ans = 0;
        while(number > 0)
        {
            int rem = number % 10;
            ans += rem * rem;
            number /= 10;
        }

        return ans;
    }





    //Questions 8: Middle of a Linked List
    public ListNode middleNode(ListNode head)
    {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next;
        }


        return slow;
    }

    
    // ======================
    // Utility Methods
    // ======================


    public void insertLast(int val)
    {
        if(tail == null)
        {
            insertFirst(val);
            return;
        }

        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }

    public void insertFirst(int val)
    {
        Node node = new Node(val);

        node.next = head;
        head = node;

        if(tail == null)
        {
            tail = head;
        }

        size++;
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

        Node(int value, Node next)
        {
            this.value = value;
            this.next = next;
        }
    }
}

/*
When LinkedList object / Node object is created: 
1. Allocate object in heap.
2. Give all fields default values.
3. Run constructor.
4. Apply constructor assignments.

*/