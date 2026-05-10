public class Rev 
{
    public static void main(String[] args) 
    {
       System.out.println(rev2(1234));
    }

    /* 
    static int sum=0;
    static void rev1(int n)
    {
        if(n==0)
            return;

        int rem=n%10;
        sum=sum*10+rem;
        rev1(n/10);
    }
        */
    //See notebook:
    //Sometimes you might need some additional variables in the argument in that case make another function.

    
    static int rev2(int n)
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

        return (n%10)*(int)Math.pow(10,digits-1)+helper(n/10,digits-1);
    }
}
