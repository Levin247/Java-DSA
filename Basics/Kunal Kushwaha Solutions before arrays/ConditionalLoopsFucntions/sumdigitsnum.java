import java.util.Scanner;// Intermediate Java Prgms
                         // Prgm No.24:Sum Of A Digits Of Number
public class sumdigitsnum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=in.nextInt();
        in.close();
        System.out.println("Sum of Digits: "+sumDig(Math.abs(num)));
    }
    static int sumDig(int num)
    {
        int sum=0;
        while(num>0)
        {
        sum+=num%10;
        num/=10;
        }
        return sum;
    }
}
// For negative numbers ignore sign: Eg: -456 then sum of digits is:   15
