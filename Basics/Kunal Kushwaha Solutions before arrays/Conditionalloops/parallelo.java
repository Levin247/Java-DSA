import java.util.Scanner;
public class parallelo {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the base and height:");
        float a=in.nextFloat();
        float b=in.nextFloat();
        in.close();
        System.out.println("Area of parallelogram: "+a*b+" sq.units");
    }
}
