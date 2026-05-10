import java.util.Scanner;
public class rhomb {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Available options are:");
        System.out.println("1.Entering the diagonals.");
        System.out.println("2.Entering the base and height.");
        System.out.println("Enter your choice:");
        int a=in.nextInt();
        switch(a)
        {
            case 1:
            {
            System.out.println("Enter the lenght of the diagonals:");
            float d1=in.nextFloat();
            float d2=in.nextFloat();
            System.out.println("Area of Rhombus: "+d1*d2/2+" sq.units");
            break;
            }

            case 2:
            {
                System.out.println("Enter the base and height:");
                float b=in.nextFloat();
                float h=in.nextFloat();
                System.out.println("Area of Rhombus: "+b*h+" sq.units");
                break;
            }
             default:
            System.out.println("Invalid Entry");

        }
        in.close();                 // Anyways input should not leak so instead of writing it in the cases why not put it at the end for
                                    // better efficiency.
        }
}
