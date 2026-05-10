import java.util.Scanner;
public class Fiboseries {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the limit:");
        int n=in.nextInt();
        in.close();
        int a=0;
        int b=1;
        for(int i=2;i<=n;i++)
        {
            int temp=b;
            b=b+a;
            a=temp;
        }
        if(n==0)
        System.out.println("The Value at 0th position : 0");
        if(n==1)
        System.out.println("The Value at 1st position : 1");
        if(n>=2)
        System.out.println("Value at "+n+"th position: "+b);
    }
}

//Check-  Print fibonacci series till nth term fully