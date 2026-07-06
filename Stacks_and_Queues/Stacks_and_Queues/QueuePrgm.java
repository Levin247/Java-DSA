public class QueuePrgm
{
   //Second Prgm : Queues
   //SEE NOTEBOOK


   //Queue is an interface here.So Stack is a class and Queue is an interface.
   //Queue<Integer> queue = new Queue<Integer>();
   //This line is giving error bcuz Queue is an interface and not a Class and in Java we cannot create an object of an interface.                     It will give an error like: Queue is abstract; cannot be instantiated.

   //CorrectWay: You create an object of a class that implements the Queue interface.

   //See QueueNext.java Prgm

   Queue<Integer> queue  = new Queue<>();//This is wrong and will give us an error as Queue is an interface and we cannot create objects of an interface.


}
