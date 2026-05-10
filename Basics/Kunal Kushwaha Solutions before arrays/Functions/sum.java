import java.util.Scanner;// Prgm No.4:Write a program to print the sum of two numbers entered by user
                         // by defining your own method.
public class sum {
    public static void main(String[] args) {
        System.out.println("Sum: "+Sum());
    }
    static float Sum()
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two number:");
        float a=in.nextFloat();
        float b=in.nextFloat();
        in.close();
        float sum=a+b;
        return sum;
    }
}
