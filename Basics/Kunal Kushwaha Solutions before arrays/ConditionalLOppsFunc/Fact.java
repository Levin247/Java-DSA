import java.util.Scanner;// Itermediate Java Prgms
                         //Prgm No.1:Factorial Program In Java
public class Fact
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num=in.nextInt();
        in.close();
       if(Facti(num)==0)
       System.out.println("Invalid Input");
       else
       System.out.println("Factorial of "+num+" is "+Facti(num));
    }
    static long Facti(int n)// See here when int is the return type for numbers from 20 and above the range is 
                            //croissed so it starts showing us the result in negative so use long.
    {
        if(n>=0)
        {
        long fact=1;
        for(int i=1;i<=n;i++)
        fact*=i;
        return fact;
        }
        else
        return 0;// The thing is that even tho my return type is long it overflows so np.
    }
}