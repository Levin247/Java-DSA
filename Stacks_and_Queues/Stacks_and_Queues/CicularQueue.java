public class CicularQueue 
{
    //Seventh Prgm

    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    protected int end = 0;
    protected int front = 0;
    private int size = 0;



    public CicularQueue()
    {
        this(DEFAULT_SIZE);
    }

    public CicularQueue(int size)
    {
        this.data = new int[size];
    }

    public boolean isFull()
    {
        return size == data.length;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public boolean insert(int item)
    {
        if(isFull())
        {
            return false;
        }

        data[end++] = item;
        end = end % data.length;
        size++;
        return true;
    }

    public int remove() throws QueueExceptions
    {
        if(isEmpty())
        {
            throw new QueueExceptions("Queue is Empty");
        }

        int removed  = data[front];

        //Shift the elements to the left.
        for(int i = 1; i < end; i++)
        {
            data[i-1] = data[i];
        }

        end--;

        return removed;
    }


}
