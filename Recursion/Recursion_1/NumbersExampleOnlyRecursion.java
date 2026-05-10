public class NumbersExampleOnlyRecursion 
{
    public static void main(String[] args) 
    {
        print(1);
    }

    static void print(int n) 
    {
        if (n == 5) 
        {
            System.out.println(n);
            return;
        }
        System.out.println(n);
        print(n + 1);

        System.out.println("My name is Levin");
        //This is tail recursion as I have printed what I wanted to print , after that function is like I don't care,do what you want to do.*/ 
        /* This is tail recursion bcuz I'm only calling the function with it's next input at the end and there is no other operation associated with it( meaning with the function ). */
    }
}
