public class QueueMain 
{
    public static void main(String[] args) throws QueueExceptions
    {
        CustomQueue queue = new CustomQueue(5);
        queue.insert(3);
        queue.insert(6);
        queue.insert(5);
        queue.insert(19);
        queue.insert(1);

        queue.display();

        System.out.println(queue.remove());
        //Remove takes O(n) time and it's not good, so what we do is have a circular queue structure.
        //See 

        queue.display();
    }
}
