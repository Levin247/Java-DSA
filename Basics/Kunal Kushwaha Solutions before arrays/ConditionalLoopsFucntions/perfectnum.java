import java.util.Scanner;// Intermediate Prgms
                         // Prgm No.22:Perfect Number In Java
public class perfectnum {
    public static void main(String[] args) {
       Scanner in=new Scanner(System.in);
       System.out.println("Enter a Number:");
       int num=in.nextInt();
       in.close();
       if(num<=0)
       {
        System.out.println("Invalid Input");
        System.exit(0);
       }
       if(isPer(num))
       System.out.println(num+" is a Perfect Number.");
       else
       System.out.println(num+" is not a Perfect Number.");
    }
    static boolean isPer(int num)
    {
        int n=num;
        int sum=0;
       for(int i=1;i<=n/2;i++)
       {
       if(n%i==0)
       sum+=i;
       }
    if(sum==num) return true;
    else return false;
}
}



// Perfect number : Sum of all proper divisors(meaning excluding the number itself as divisor) gives the 
// original number.
