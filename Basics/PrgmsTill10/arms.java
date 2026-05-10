import java.util.Scanner;
public class arms
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num =in.nextInt();
        in.close();
        if(isArms(num))
        System.out.println("Arms");
        else
        System.out.println("Not Arms");
    }

    static boolean isArms(int num)
    {
        int temp=num;
        int c=0;
        while(temp>0)
        {
            temp/=10;
            c++;
        }
        temp=num;
        int sum=0;
        while(temp>0)
        {
            int rem=temp%10;
            sum+=(int)(Math.pow(rem,c));
            temp/=10;
        }
        if(sum==num)
        return true;
        else
        return false;
    }
}