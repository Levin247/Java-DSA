import java.util.Scanner;
public class Volcylinder {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the radius and height:");
        float r=in.nextFloat();
        float h=in.nextFloat();
        in.close();
        System.out.printf("Volume of Cylinder: %.3f cubic units",Math.PI*Math.pow(r,2)*h);
    }
}
