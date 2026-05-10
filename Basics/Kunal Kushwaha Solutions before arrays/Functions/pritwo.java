import java.util.Scanner;
public class pritwo {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the limits:");
        int a=in.nextInt();
        int b=in.nextInt();
        in.close();
        isPrime(a,b);
    }
static void isPrime(int a,int b)
{
    for(int i=Math.min(a,b);i<=Math.max(a,b);i++)
    {
        for(int j=2;j<=Math.sqrt(i);j++)
        {
            if(j%2==0)
            System.out.println(j+" ");
        }
    }
}
}
