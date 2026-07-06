public class HappyNumber
{
    // Question 7: Happy Number
    public boolean isHappy(int n)
    {
        int slow = n;
        int fast = n;

        do
        {
            slow = findSquare(slow);
            fast = findSquare(findSquare(fast));
        }
        while(slow != fast);
        //At the end slow and fast like if it's a Happy Number will be equal to 1, so it will exit the loop.

        if(slow == 1)
        {
            return true;
        }

        return false;
    }

    private int findSquare(int number)
    {
        int ans = 0;

        while(number > 0)
        {
            int rem = number % 10;
            ans += rem * rem;
            number /= 10;
        }

        return ans;
    }

    public static void main(String[] args)
    {
        //isHappy() is a non-static method so while calling it from a static method we use an object of the class.
        HappyNumber obj = new HappyNumber();

        int n1 = 19;
        int n2 = 2;

        System.out.println(n1 + " is Happy: " + obj.isHappy(n1));
        System.out.println(n2 + " is Happy: " + obj.isHappy(n2));
    }
}