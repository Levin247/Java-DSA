public class NumbersExample 
{
    public static void main(String[] args) 
    {
       //write a function that takes in a number and prints it.

       //Print first 5 numbers
       print1(1);
    }
    /*main function is the first function that gets called.All the function calls that happen go into the stack memory.
    See notebook.*/

    static void print1(int n)
    {
        System.out.println(n);
        print2(2);
    }

    static void print2(int n)
    {
        System.out.println(n);
        print3(3);
    }

    static void print3(int n)
    {
        System.out.println(n);
        print4(4);
    }

    static void print4(int n)
    {
        System.out.println(n);
        print5(5);
    }

    static void print5(int n)
    {
        System.out.println(n);
    }


    /* If we see here functions are calling another function.
       And we can see all these functions have one thing in common: the body and the definition of the functions are the same.  */ 
       
    /*So instead of creating another new function, can I not just call the same function again with the next number?”*/
       
}
