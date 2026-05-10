import java.util.Scanner;// Prgm No.7:To calculate Fibonacci Series up to n numbers.
public class Fibo {
   public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter the limit:");
    int n=in.nextInt();
    in.close();
    System.out.println("Fibonacci Number at "+n+"th position is: "+fibo(n));
   } 
   static int fibo(int n)
   {
    if(n==0)
    return 0;
    if(n==1)
    return 1;
    int a=0;
    int b=1;
    for(int i=2;i<=n;i++)
    {
        int temp=b;
        b+=a;
        a=temp;
    }
    return b;
   }
}
