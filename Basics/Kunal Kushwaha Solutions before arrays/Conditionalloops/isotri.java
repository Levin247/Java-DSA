import java.util.Scanner;
public class isotri {
    public static void main(String[] args){
Scanner in=new Scanner(System.in);
System.out.println("Enter 2 equal sides(a) and the base(b):");
float a =in.nextFloat();
float b=in.nextFloat();
in.close();
float ar=(float)(b/4*Math.sqrt(4*Math.pow(a,2)-Math.pow(b,2)));
System.out.println("Area of isoceles triangle: "+ar+" sq.units");
}
}
