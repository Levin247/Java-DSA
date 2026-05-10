import java.util.Scanner;
public class subprodsum {
   public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter the integer:");
    int n=in.nextInt();
    in.close();
    int sum=0;
    int prod=1;
    while(n>0)
    {
        int rem=n%10;
        sum+=rem;
        prod*=rem;
        n=n/10;
    }
    System.out.println("Product-Sum: "+(prod-sum));
   } 
}
