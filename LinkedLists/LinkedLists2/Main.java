public class Main
{
    public static void main(String[] args) 
    {

        //Right now here all the methods are operating on the list object that called it.
        LL list=new LL();
        list.insertFirst(3);
         //There is only one LinkedList object here.
        //We are accessing the functions like what is a class it's a group of properties and functions right so here LL is the class and it's object is list and using that list object we are accessing the functions that is the insertFirst() and all like that.

        //We are calling the method insertFirst() on the LL object list here.
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);

        list.display();

        list.insertLast(99);

        //This is insertion at a particular position.
        list.insert(100,3);

        list.display();
        System.out.println(list.deleteFirst());

        list.display();

        System.out.println(list.deleteLast());
        list.display();

        System.out.println(list.delete(2));
        list.display();

        list.insertRecursion(88, 2);
        list.display();
        
    }
}