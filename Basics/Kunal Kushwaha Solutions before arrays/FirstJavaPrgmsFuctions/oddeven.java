import java.util.Scanner;// Prgm No:1:Write a program to print whether a number is even or odd, also take
                        // input from the user.
public class oddeven
{
    public static void main(String[] args) {
      Scanner in=new Scanner(System.in);
      System.out.println("Enter a number:");
      int n=in.nextInt();
      in.close();
      if(oddEven(n))
      System.out.println(n+" is an Even Number.");
      else
      System.out.println(n+" is an Odd Number.");
    }
    static boolean oddEven(int n)
    {
       if(n%2==0)
       return true;
       else
       return false;
    }
}