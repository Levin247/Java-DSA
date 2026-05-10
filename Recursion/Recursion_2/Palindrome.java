public class Palindrome 
{
    public static void main(String[] args) 
    {
       System.out.println(palin(121));

    }
    static int rev(int n)
    {
         int digits=(int)Math.log10(n)+1;
         return helper(n,digits);
    }
    static int helper(int n,int digits)
    {
        if(n%10==n)
        {
            return n;
        }

        //Doing explicit conversion here bcuz pow return double value.
        return (n%10)*(int)Math.pow(10,digits-1)+helper(n/10,digits-1);
    }

    static boolean palin(int n)
    {
        return n==rev(n);
    }
}
