import java.util.Scanner;// Prgm No.6:Write a program to print the circumference and area of a circle of
                         // radius entered by user by defining your own method.
public class circle {
 
    public static void main(String[] args) {
        Circle();
    }
    static void Circle()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the radius:");
        float r=in.nextFloat();
        in.close();
        System.out.printf("Area of Circle: %.2f sq.units\n",Math.PI*Math.pow(r,2));
        System.out.printf("Circumference of Circle: %.2f units",2*Math.PI*r);
    }
}
