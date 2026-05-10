public class digitsum 
{
    public static void main(String[] args) 
    {
        int ans=digitSum(1342);
        System.out.println(ans);

       int ans1=prod(1342);
       System.out.println(ans1);
    }


    static int digitSum(int n)
    {
        if(n==0)
        {
            return 0; 
        }
        else
        {
            return (n%10)+digitSum(n/10);
        }
    }

    static int prod(int n)
    {
        if(n%10==n)
            return n;

        return (n%10)*prod(n/10);
    }
}
