import java.util.Scanner;
public class Volsphere {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the radius:");
        float r=in.nextFloat();
        in.close();
        System.out.printf("Volume of Sphere is: %.2f cubic units",4.0/3*Math.PI*Math.pow(r,3));
    }
}
