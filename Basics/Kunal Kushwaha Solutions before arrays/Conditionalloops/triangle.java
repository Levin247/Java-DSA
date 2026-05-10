import java.util.Scanner;
public class triangle {
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the height and base:");
        float a=in.nextFloat();
        float b=in.nextFloat();
        in.close();
        System.out.println("Area of Triangle: "+(1.0f/2*b*a)+" sq.units");/*See 1/2=0 as int/int=int and so for 1/2 to return 0.5 we need atleast
                                                                    one of the operand as float or double like 1.0/2 or 1/2.0  */
    } 
    
}
/*import java.util.Scanner;

public class triangle {
    psvm(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the height and base:");
        float a = scanner.nextFloat();
        float b = scanner.nextFloat();
        scanner.close();
        System.out.println("Area of triangle: " + (0.5f * b * a)    }
}*/
