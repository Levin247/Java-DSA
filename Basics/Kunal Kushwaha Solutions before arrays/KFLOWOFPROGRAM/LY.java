import java.util.Scanner;
public class LY
{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a year:");
        int yr= input.nextInt();
        input.close();
        if(yr%4==0){
            if(yr%100==0){
                if(yr%400==0)
                System.out.println(yr+" is a leap year.");
                else 
                System.out.println(yr+" is not a leap year");
            }
        else
        System.err.println(yr+ " is a leap year.");
        }
        else
        System.out.println(yr+" is not a leap year.");
    }
}