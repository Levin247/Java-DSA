public class Main2
{
    public static void main(String[] args) 
    {
        LL2 list=new LL2();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);

        list.insertLast(99);

        //This is insertion at a particular psoition
        list.insert(100,3);


        list.display();
        System.out.println(list.deleteFirst());

        list.display();

        System.out.println(list.deleteLast());
        list.display();
    }
}
