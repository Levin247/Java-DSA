import java.util.Scanner;
public class CSAcylindr {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the radius and height:");
        float r =in.nextFloat();
        float h=in.nextFloat();
        in.close();
        System.out.printf("Curved Surface Area of Cylinder: %.2f sq.units",2*Math.PI*r*h);
    }
    
}
