public class Nto1
{
    public static void main(String[] args)
    {
        //fun(5);
        //funRev(5);
        funBoth(5);
    }

    static void fun(int n)
    {
        if(n==0)
        {
            return;
        }
        System.out.print(n+" ");
        fun(n-1);
        //This shows:
        //Code before recursive call → executes while going down.
        //This is an example of tail recursion.
    } 


    static void funRev(int n)
    {
        if(n==0)
        {
            return;
        }
        funRev(n-1);
        System.out.print(n+" ");
        //This shows:
        //Code after recursive call → executes while coming back up.
    }

    static void funBoth(int n)
    {
        if(n==0)
        {
            System.out.println();
            return;
        }
        System.out.print(n+" ");
        funBoth(n-1);
        System.out.print(n+" ");
    }
}