public class LL2
{

    private Node head;
    private Node tail;

    private int size;

    public LL2()
    {
        this.size=0;
    }

    //Insert at First
    public void insertFirst(int val)
    {
        //Create a new node firstly
        Node node=new Node(val);
        node.next=head;
        head=node;

        /*We do this to check if it's the first item 
        being added. */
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
        /*Not starting from 0 as 0 means first node 
        itself and head is pointing to the first node 
        right so no point of it starting from 0.*/

        /*This will stop when it reaches behind 
        the node before the index. */
        for(int i=1;i<index;i++)
        {
            temp=temp.next;   
        }

        //Creating the Node and I'm passing to the constructor,so check that.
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

    /*So when I put any index over here it will 
      return reference pointer to that node.*/
    
    public Node get(int index)
    {
        Node node=head;

        for(int i=0;i<index;i++)
        {
            node=node.next;
        }

        return node;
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

        return val;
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

    //Constructor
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
}
