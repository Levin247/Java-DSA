import java.util.Scanner;
public class rectangle {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length and breadth:");
        float len=sc.nextFloat();
        float bd=sc.nextFloat();
        sc.close();
        System.out.println("Area of Rectangle: "+len*bd+" sq.units");
    }
    
}
