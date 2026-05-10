import java.util.Scanner;// Prgm No.7:To calculate Fibonacci Series up to n numbers.
public class FiboUpton {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Limit:");
        int n=in.nextInt();
        in.close();
        Fibo(n);
    }
    static void Fibo(int n)
    {
        System.out.print("Fibonacci Series:");
        int a=0;
        int b=1;
        if(n==0)
        System.out.println("0");
        if(n==1)
        System.out.println("0 1");
         
        if(n!=0 && n!=1)
        {
            System.out.print("0 1 ");
            for(int i=2;i<=n;i++)
           {
              int temp=b;
              b+=a;
              System.out.print(b+" ");
              a=temp;
           }
        }
}

}
