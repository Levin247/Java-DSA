import java.util.Scanner;
public class Volcone {
    public static void main(String[] args)
    {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the radius and height:");
        float r=in.nextFloat();
        float h=in.nextFloat();
        in.close();
        System.out.printf("Volume of cone: %.3f cubic units",1.0/3*Math.PI*Math.pow(r,2)*h);
    }
}
