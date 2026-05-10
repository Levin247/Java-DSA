import java.util.Scanner;   //Flow Of Program
                           //Prgm No.1:Input a year and find whether it is a leap year or not.
class Leapyear
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a Year:");
        int yr=in.nextInt();
        in.close();
        if(isLY(yr)==true)
        System.out.println(yr+" is a Leap Year.");
        else
        System.out.println(yr+" is not a Leap Year.");
        
    }
    static boolean isLY(int yr)
    {
        if(yr%4==0)
        {
            if(yr%100==0)
            {
                if(yr%400==0)
                return true;
                else
                return false;
            }
            else
            return true;
        }
        else
        return false;
    }
}