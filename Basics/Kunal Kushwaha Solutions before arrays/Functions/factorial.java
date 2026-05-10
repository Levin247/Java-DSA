import java.util.Scanner;//Prgm No.9:Write a program to print the factorial of a number by defining a 
//method named 'Factorial'. Factorial of any number n is represented by n! and is 
//equal to 1 * 2 * 3 * .... * (n-1) *n.
public class factorial 
{
    
   public static void main(String[] args) 
   {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a number:");
    int num=in.nextInt();
    in.close();
    System.out.println("Factorial of "+num+": "+fact(num));
   } 
   static int fact(int n)
   {
    int fact=1;
    for (int i=1;i<=n;i++)
    fact*=i;
    return fact;
   }
}
