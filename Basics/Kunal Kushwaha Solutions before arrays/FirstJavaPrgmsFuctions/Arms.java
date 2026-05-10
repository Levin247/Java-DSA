import java.util.Scanner;// Prgm No.9:To find Armstrong Number between two given number.
public class Arms {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num=in.nextInt();
        in.close();
        if(isArms(num))
        System.out.println(num+" is an Armstrong Number");
        else
        System.out.println(num+" is not an Armstrong Number");
    }
    static boolean isArms(int num)
    {
        int temp=num;
        int c=0;
        while(num>0)// Tells No.of digits.
        {
            num/=10;
            c++;
        }
        num=temp;
        int sum=0;
        while(num>0)
        {
            int rem=num%10;
            sum+=(int)Math.pow(rem,c);
            num/=10;
        }
        if(sum==temp)
        return true;
        else
        return false;
    }
}
