import java.util.Scanner;
public class perirectang {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the length and the breadth of the rectangle:");
        float l=in.nextFloat();
        float b=in.nextFloat();
        in.close();
        System.out.printf("Perimeter of Rectangle: %.2f units",2*(l+b));
    }
}
