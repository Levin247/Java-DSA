import java.util.Scanner;// Intermediate Java Prgm
                         // Prgm No.18:Future Investment Value
public class FutuInves {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Investment Amount, Annual Interst Rate and Number of years:");
        double val=in.nextDouble();
        double rt=in.nextDouble();
        double y=in.nextDouble();
        in.close();
        System.out.printf("Future Investment Value: %.2f",FI(val,rt,y));
    }
    static double FI(double val,double rt,double y)
    {
        return val*Math.pow((1+rt/100),y);
    }
}
// You made mistake the actual statement is: System.out.printf("%.2f",+FI()); OR System.out.printf("%.2f",+FI());
//Both works but the more correct way is the first one. But System.out.printf("%.2f"+FI()); is incorrect.
