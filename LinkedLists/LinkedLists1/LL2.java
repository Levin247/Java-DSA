public class LL2
{
    //Here class is Linked Lists for the below point.
    //A class that keeps track of nodes using references (head, tail) where each node stores data and a reference to the next node.
    private Node head;
    private Node tail;


    private int size;


    //Whenever a new LinkedList object is created, it should start empty, and an empty list has size 0. That's why the constructor initializes size. Although in Java, it would be 0 by default anyways.
    //this.size as LL2 object is a LinkedList and it's new everytime so has size = 0.
    public LL2()
    {
        this.size=0;
    }



    //Insert at First
    public void insertFirst(int val)
    {

        
        //Create a new node firstly.
        Node node=new Node(val);//creates a new Node object every time insertFirst() is called.The variable node is the same name, but it is a new local variable instance for each method call.

        
        //When the method finishes,the local variable node disappears, but the actual Node object remains because head points to it.
         
        node.next=head; //Here :  References are being copied.
        head=node;//head points to where the node reference variable was pointing to the Node object.

        /*We do this to check if it's the first item 
        being added. */

        //After that we don't need to move tail as tail then example if the list was empty then after that we added one node and then the head and tail would point to one node but as we keep adding tail will always be on the first node we added and as that node becomes the last node for every insertion it doesn't matter like we don't need to move it.
        if(tail==null)
        {
            tail=head;
        }
        size+=1;


        /*

        When head = null, it means head is not pointing to any node.
        null does not represent a special object; it simply means "no reference".
         
        */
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

        /*

        We are not explicitly deleting the first node.

        By doing:
        head = head.next;
 
        head now points to the second node, making it the new first node.
 
        The old first node still exists in memory and its next reference still points to the second node, but no reference in the program(such as head or tail) can reach that old node anymore.

        Since the old node has become unreachable, it becomes eligible for Java's Garbage Collection, which will automatically free its memory at a later time.

        */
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
        //If node with value not found, null we will return.
        return null;
    }

    //Delete the Last Element
    public int deleteLast()
    {
        
        //size = number of nodes
        //index = position of a node ( assume it starts from 0 as LinkedLists have no indices).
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

        /*Get the previous node of the index where u want
          to remove.*/
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        size--; 

        return val;

    }


    //Display
    public void display()
    {
        Node temp=head;

        //Either temp points to an object of type Node or it points to null(which is it points to nothing)
        while(temp!=null)
        {
            System.out.print(temp.value+" -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }


//This is like a data structure and it(the data structure) will have the below mentioned properties.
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


//Java reads the entire class before compiling it.

/*
Notice something important:

head, tail, and size are fields of the object.

Since the object is in the heap, its fields are also stored inside that heap object.

STACK                    HEAP
-----                    -------------------
list  -----------------> LL2 Object
                          head = null
                          tail = null
                          size = 0
                         -------------------





They are not. They are part of the LL2 object, and since the object is in the heap, they live in the heap too. Only the reference variable list is on the stack.
*/
