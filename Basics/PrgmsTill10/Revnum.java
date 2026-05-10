import java.util.Scanner;
    public class Revnum
    {
    public static void main(String[] args)
    {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=in.nextInt();
        in.close();
        int ans=0;
        while(num>0)
        {
            int rem=num%10;
            num/=10;
            ans=ans*10+rem;
        }
        System.out.println(ans);
    }
}
