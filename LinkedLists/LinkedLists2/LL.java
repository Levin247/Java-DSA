import Questions11to17.ListNode;

public class LL
{
    private Node head;
    private Node tail;
    private int size;


    public LL()
    {
        this.size=0;
    }


    //Insert at First
    public void insertFirst(int val)
    {
        Node node=new Node(val);

        node.next=head;
        head=node;

        if(tail==null)
        {
            tail=head;
        }
        size+=1;

    }


    //Insert at Last
    public void insertLast(int val)
    {
        if(tail==null)
        {
            insertFirst(val);
            return;
        }

        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++;
    }

    //Insertion at a Particular Position
    public void insert(int val,int index)
    {
        if(index==0)
        {
            insertFirst(val);
            return;
        }


        if(index==size)
        {
            insertLast(val);
            return;
        }

        Node temp = head;
        for(int i=1;i<index;i++)
        {
            temp=temp.next;
        }

        Node node=new Node(val,temp.next);
        temp.next=node;
        size++;
    }


    //Delete at First
    public int deleteFirst()
    {
        int val=head.value;
        head=head.next;

        if(head==null)
        {
            tail=null;
        }
        size--;
        return val;

    }


    public Node get(int index)
    {
        Node node=head;

        for(int i=0;i<index;i++)
        {
            node=node.next;
        }

        return node;
    }

    //Returning the Node which has the value
    public Node find(int value)
    {
        Node node=head;

        while(node!=null)
        {
            if(node.value == value)
            {
                return node;
            }
            node=node.next;
        }

        return null;
    }

    //Delete the Last Element
    public int deleteLast()
    {

        if(size<=1)
        {
            return deleteFirst();
        }

        Node secondLast=get(size-2);
        int val=tail.value;
        tail=secondLast;
        tail.next=null;
        size--;

        return val;

    }


    //Deletion from a particular index
    public int delete(int index)
    {
        if(index==0)
        {
            return deleteFirst();
        }

        if(index==size-1)
        {
            return deleteLast();
        }

        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        size--;

        return val;

    }


    //Question 1
    //Insert using Recursion
    public void insertRecursion(int val , int index)
    {
        head=insertRec(val, index, head);
    }

    private Node insertRec(int val , int index , Node node)
    {
        if(index==0)
        {
            Node temp = new Node(val,node);
            size++;
            return temp;
        }

        node.next=insertRec(val , index-1 , node.next);

        return node;
    }


    //Questions 2 : Remove Duplicates in a Sorted LL
    public void duplicates()
    {
        Node node = head;

        while(node.next!=null)
        {
            if(node.value == node.next.value)
            {
                node.next=node.next.next;
                size--;
            }
            else
            {
                node=node.next;
            }
        }
        tail = node;
        tail.next = null;
    }


    //Question 3: Merge two sorted Lists
    public static LL merge(LL first, LL second)
    {
        Node f=first.head;
        Node s=second.head;

        LL ans = new LL();

        while( f != null && s != null)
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
            f=f.next;
        }

        while(s!=null)
        {
            ans.insertLast(s.value);
            s=s.next;
        }

        return ans;
    }


    //Question 4: Fast and Slow Pointer: Linked List Cycle Detection

    //Leetcode Basis

    public boolean hasCycle(ListNode head)
    {
        //Starting fast and slow pointers from the head.
        ListNode fast = head;
        ListNode slow = head;


        while(fast != null && fast.next != null)
        {
            //Moving fast ahead by two
            fast = fast.next.next;
            //Moving slow ahead by one
            slow  = slow.next;

            if(fast == slow)
            {
                return true;
            }
        }

        return false;
    }



    //Question 5
    //Find the length of the cycle.
    public int lengthCycle(ListNode head)
    {
        ListNode fast = head;
        ListNode slow = head;

        while( fast != null && fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow)
            {
                //Calculate the length
                ListNode temp = slow;
                int length = 0;
                //I want the loop to run atleast once as if I use while loop like while(temp != slow) and as temp is equal to slow initially it won't run, so I use do while loop.

                do
                {
                    temp=temp.next;
                    length++;
                }while(temp != slow);
                

                return length;
            }
        }
        return 0;

    }





   


    //Display
    public void display()
    {
        Node temp=head;

        while(temp!=null)
        {
            System.out.print(temp.value+" -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    private class Node
    {
        private int value;
        private Node next;

        public Node(int value)
        {
            this.value=value;
        }

        public Node(int value,Node next)
        {
            this.value=value;
            this.next=next;
        }
    }

    public static void main(String[] args)
    {
        /*
        //Questions 2
        LL list = new LL();
        list.insertLast(1);
        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(3);
        list.insertLast(3);
        list.insertLast(3);

        list.display();
        list.duplicates();
        list.display();
        //Questions 2
        */




        //Question 3
        LL first = new LL();
        LL second = new LL();

        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);

        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(9);
        second.insertLast(14);

        first.display();
        second.display();

        LL ans = LL.merge(first, second);
        ans.display();
    }

}