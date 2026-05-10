import java.util.Scanner;
public class periequi {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the side:");
        float a=in.nextFloat();
        System.out.printf("The Perimeter of Equilateral Triangle: %.3f units",3*a);
        in.close();
    }
}
