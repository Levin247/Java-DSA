public class Fibonacci 
{
    public static void main(String[] args) 
    {
        int ans=fibo(4); 
        System.out.println(ans);
    }


    static int fibo(int n)
    {
        //base condition
        if(n<2)
        {
            return n;
        }
        return fibo(n-1)+fibo(n-2);
        /*return fibo(n-1)+fibo(n-2); This is actually the last statement in the function call.
        Here also fibo(n-1) or fibo(n-2) are not the last statements of the function call, but this is: return fibo(n-1)+fibo(n-2);

        /*Whereas in the NumbersExample Prgm print(n+1) is the last statement and that recursive function isn't like 
        this one. */
        /*So when we have the last statement as  the function call it is called tail recursion. */


        /* Now this Prgm is not tail recursion bcuz for example fibo(4) it's actually like 
        call fibo(3)+fibo(2) then do their addition and return it so it's not tail recursion. So the 
        extra step of addition and returning is not tail recursion. */

        
    }
}
