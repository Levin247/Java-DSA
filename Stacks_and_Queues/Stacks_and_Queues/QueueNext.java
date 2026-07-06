import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class QueueNext 
{
    //Third Prgm

    /*
    //Add this: Otherwise error 
    import java.util.Queue;
    import java.util.LinkedList;

    Queue<Integer> queue = new LinkedList<>();

    If we do this it will come correctly.
     */

    public static void main(String[] args) 
    {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(3);
        queue.add(6);
        queue.add(5);
        queue.add(19);
        queue.add(1);

        //What peek() does is it gets the item but does not remove the item.
        //peek() returns the element at the front of the queue without removing it.
        System.out.println(queue.peek());


        //Removes item at the front.
        System.out.println(queue.remove());
        System.out.println(queue.remove());


        //Deque: We can insert and remove from both the sides. It is known as a doubly ended queue.

        //Deque(Deck) : It is an interface.
        Deque<Integer> deque  = new ArrayDeque<>();
        //So ArrayDeque class basically provides us to create an object of the methods in Deque interface, like interface Deque is there so there should be some class over there that can implement those interface methods, so ArrayDeque is available over there.

        //So basically it has a resizeable array.

        /*
        Points:
        1.We can add or remove from both the sides.
        2.Null Elements are not allowed in this.
        3.This is not thread safe and has no capacity restrictions.
        4.It's faster than LinkedList and Stack.

        So when we do trees ArrayDeque comes in handy.
        */

        deque.add(89);
        deque.addFirst(78);
        deque.addLast(98);
        deque.removeFirst();
        //Etc, many more methods


        //SEE NOTEBOOK

    }
}
