import java.util.Scanner;// Prgm No.1:Define two methods to print the maximum and the minimum 
                         //number respectively among three numbers entered by the user.
public class maxandmin
{
    static float a,b,c;
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter three numbers:");
        a=in.nextFloat();
        b=in.nextFloat();
        c=in.nextFloat();
        in.close();
        float max=Max();
        System.out.println("Maximum among 3 numbers:"+max);
        float min=Min();
        System.out.println("Minimum among 3 numbers:"+min);
    }
    
    static float Max()
    {
        float max=Math.max(a,Math.max(b,c));
        return max;
    }
    static float Min()
    {
        float min=Math.min(c,Math.min(a,b));
        return min;
    }
}