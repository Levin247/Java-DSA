import java.util.Scanner;// Intermediate Prgms
                         // Prgm No.17: Find if a number is palindrome or not
public class palinnum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num=in.nextInt();
        in.close();
        if(Palin(num))
        System.out.println("Palindrome");
        else
        System.out.println("Not Palindrome");
    }
    static boolean Palin(int num)
    {
        int sum=0;
        int temp=num;
        while(temp>0)
        {
            int rem=temp%10;
            sum=sum*10+rem;
            temp=temp/10; 
        }
        if(sum==num)
        return true;
        else
        return false;

    }
}
// See whem we enter -121 we get 121- which we might think that where in 121-,   121 is +ve but no it isn't like that.
// For -121 and all see when I do while(-121>0) is false so doesn't go inside the loop and sum is still 0 so if(0==-121), that's why it returns false.