import java.util.Scanner;// Prgm No.9
public class palindromenum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=in.nextInt();
        in.close();
        if(Palin(num)==num)
        System.out.println(num+" is Palindrome.");
        else
        System.out.println(num+" is not Palindrome.");
    }
    static int Palin(int n)
    {
        int t=n;
        int sum=0;
        while(t>0)
        {
            int rem=t%10;
            sum*=10+rem;
            t=t/10;
        }
        return sum;
    }
}
