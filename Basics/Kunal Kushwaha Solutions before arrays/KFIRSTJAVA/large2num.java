import java.util.Scanner; //5
public class large2num
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        double a=in.nextDouble();
        double b=in.nextDouble();
        in.close();
        double c=Math.max(a,b);
        System.out.println("Largest Number:"+c);
    }
}