import java.util.Scanner;
public class arms {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=in.nextInt();
        in.close();
       if(Arms(num)==num)
        System.out.println("Armstrong");
        else
        System.out.println("Not Armstrong");
    }
    static int Arms(int num)
    {
       int c=0;
       int temp=num;
       while(temp>0)
       {
        temp/=10;
        c++;

       }
       int sum=0;
       temp=num;
       while(temp>0)
       {
        int rem=temp%10;
        sum+=Math.pow(rem,c);
        temp/=10;
       }
       return sum;
    }
    
}
