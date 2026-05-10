import java.util.Scanner;
public class equitri {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the side:");
        float a=in.nextFloat();
        in.close();
        System.out.println("Area of Equilateral triangle: "+Math.sqrt(3)/4*Math.pow(a,2)+" sq.units");
    }
}
