import java.util.Scanner; //Flow Of Program
                          //Prgm No.2:Take two numbers and print the sum of both.
public class TwoNumSum {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two Numbers:");
        double a=in.nextDouble();
        double b=in.nextDouble();
        in.close();
        System.out.println("Sum = "+sum(a,b));
    }
    static double sum(double a,double b)
    {
        return a+b;
    }
}
