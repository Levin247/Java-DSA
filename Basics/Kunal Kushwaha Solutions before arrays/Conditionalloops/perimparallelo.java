import java.util.Scanner;
public class perimparallelo {
    public static void main(String[] args)
    {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the base and side:");
        float b=in.nextFloat();
        float s=in.nextFloat();
        in.close();
        System.out.printf("Perimeter of Parallelogram: %.2f units",2*(b+s));

    }
}
