import java.util.Scanner;
public class Factorial {
   public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=in.nextInt(); 
    if(n<0)
    {    
    System.out.println("Factorial is Undefined."); 
    return;                                             /*See if return is not there even for negative numbers Factorial=1 will be printed 
                                                        so to avoid it I use return, as the return statement does not just 
                                                        exit the if block — it exits the entire method that it's inside.
                                                       Factorials aren't possible for negative numbers so do a check:
                                                        Factorial of numbers greater than 12 can exceed the int limit so use long.*/
    }
    in.close();                                                    
    long fact=1;                                                         
    for(int i=1;i<=n;i++)
    {
        fact*=i;
   } 
   System.out.println("Factorial of "+n+": "+fact);
}
}
