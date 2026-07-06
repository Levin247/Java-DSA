public class Main
{
    public static void main(String[] args)
    {
        RecursionReverse list = new RecursionReverse();

        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(3);
        list.insertLast(4);
        list.insertLast(5);

        System.out.println("Before Reverse:");
        list.display();

        list.reverse();

        System.out.println("After Reverse:");
        list.display();
    }
}