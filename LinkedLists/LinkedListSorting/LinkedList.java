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
    // Insert At First
    // ======================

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

    // ======================
    // Insert At Last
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

    // ======================
    // Get Node At Index
    // ======================

    public Node get(int index)
    {
        Node node = head;

        for(int i = 0; i < index; i++)
        {
            node = node.next;
        }

        return node;
    }

    // ======================
    // Recursive Bubble Sort
    // ======================

    public void bubbleSort()
    {
        bubbleSort(size - 1, 0);
    }

    private void bubbleSort(int row, int col)
    {
        if(row == 0)
        {
            return;
        }

        if(col < row)
        {
            Node first = get(col);
            Node second = get(col + 1);

            if(first.value > second.value)
            {
                // Swap

                if(first == head)
                {
                    head = second;
                    first.next = second.next;
                    second.next = first;
                }

                else if(second == tail)
                {
                    Node prev = get(col - 1);

                    prev.next = second;
                    tail = first;

                    first.next = null;
                    second.next = tail;
                }

                else
                {
                    Node prev = get(col - 1);

                    prev.next = second;
                    first.next = second.next;
                    second.next = first;
                }
            }

            bubbleSort(row, col + 1);
        }
        else
        {
            bubbleSort(row - 1, 0);
        }
    }

    // ======================
    // Display
    // ======================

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

    // ======================
    // Node Class
    // ======================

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