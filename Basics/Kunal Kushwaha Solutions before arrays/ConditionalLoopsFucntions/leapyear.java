import java.util.Scanner;//Intermediate Java Prgms
                        //Prgm No.23:Check Leap Year Or Not

public class leapyear {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a year:");
        int y=in.nextInt();
        in.close();
        if(y<=0)
        {
            System.out.println("Invalid Input");
            System.exit(0);
        }
        isLY(y);
    }
    static void isLY(int y)
    {
       if(y%4==0)
       {
        if(y%100==0)
        {
            if(y%400==0)
            System.out.println("Leap Year");
            else
            System.out.println("Not Leap Year");
        }
        else
        System.out.println("Leap Year");
       }
       else
       System.out.println("Not Leap Year");
    }
}