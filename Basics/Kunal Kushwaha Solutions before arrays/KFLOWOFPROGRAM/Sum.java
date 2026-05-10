import java.util.Scanner;
public class Sum
{
    public static void main(String[] args)
    {
        Scanner input =new Scanner(System.in);
            System.out.println("Enter 2 numbers:");
            int a=input.nextInt();
            int b=input.nextInt();
            input.close();
            int c=a+b;
            System.out.println("Sum of "+a+"+"+b+"="+c);
    }
}