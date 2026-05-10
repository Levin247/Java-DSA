public class JustFibonacci
{
    public static void main(String[] args) 
    {
        int ans=fibo(4); 
        System.out.println(ans);
    }


    static int fibo(int n)
    {
        if(n<2)
        {
            return n;
        }
        return fibo(n-1)+fibo(n-2); 
    }

    //The complexity of recursion is (1.6)^n and not 2^n.
}

