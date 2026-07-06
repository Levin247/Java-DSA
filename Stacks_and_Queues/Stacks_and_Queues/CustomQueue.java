//Sixth Prgm
public class CustomQueue
{
    //Queue Main + QueueExceptions
    //We will solve with one pointer and not two.
    private int[] data;
    private static final int DEFAULT_SIZE = 10;
    int end = 0;//Pointer pointing towards the end.
    //We can also start from -1.



    public CustomQueue()
    {
        this(DEFAULT_SIZE);
    }

    public CustomQueue(int size)
    {
        this.data = new int[size];
    }

    public boolean isFull()
    {
        return end == data.length;
    }

    public boolean isEmpty()
    {
        return end == 0;
    }


    public boolean insert(int item)
    {
        if(isFull())
        {
            return false;
        }

        data[end++] = item;
        return true;
    }

    public int remove() throws QueueExceptions
    {
        if(isEmpty())
        {
            throw new QueueExceptions("Queue is Empty");
        }

        int removed  = data[0];

        //Shift the elements to the left.
        for(int i = 1; i < end; i++)
        {
            data[i-1] = data[i];
        }

        end--;

        return removed;
    }

    //Displaying the element at the front.
    public int front() throws QueueExceptions
    {
        if(isEmpty())
        {
            throw new QueueExceptions("Queue is Empty");
        }

        return data[0];
    }

    public void display()
    {
        for(int i = 0; i < end; i++)
        {
            System.out.print(data[i]+" <- ");
        }
        System.out.println("END");
    }

}