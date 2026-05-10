import java.util.Scanner; // Prgm No.5:Define a method that returns the product of two 
                          //numbers entered by user.
public class prod {
    public static void main(String[] args) {
       System.out.println("Product: "+Prod()); 
    }
    static float Prod()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        float a=in.nextFloat();
        float b=in.nextFloat();
        in.close();
        float p=a*b;
        return p;
    }
}
