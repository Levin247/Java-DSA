import java.util.Scanner;
public class TSAcube {
   public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter the side length of the cube:");
    float a =in.nextFloat();
    in.close();
    System.out.printf("Total Surface Area of Cube: %.2f sq.units",6*Math.pow(a,2) );
   } 
}
