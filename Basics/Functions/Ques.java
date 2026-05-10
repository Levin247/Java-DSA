import java.util.Scanner;
public class Ques {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int num=in.nextInt();
        in.close();
        System.out.println(isPrime(n));// Instaed of this line I can do boolean ans=isPrime(n)
                                       // Syso(ans);
        System.out.println(isArms(num));

        // Print all 3 digit Armstrong Numbers
        for(int i=100;i<1000;i++)
        {
            if(isArms(i))
            System.out.println(i+ " ");
        }
        }
        static boolean isPrime(int n)
        {
            if(n<=1)
            return false;
            int c=2;
            while(c*c<=n)
            {
                if(n%c==0)
                return false;
                c++;
            }
            return c*c>n;
            
        }
        // Print all the three digit Armstrong Numbers
        static boolean isArms(int num)
        {
            int origi=num;
            int sum=0;
            while(num>0)
            {
                int rem=num%10;
                num=num/10;
                sum+=rem*rem*rem;//We already know that it's 3 digits so that's why we multiply three times.
            }
            if( sum==origi)// Instead of these 4 lines you can do return sum==origi
            return true;
            else
            return false;
        }
 
}
