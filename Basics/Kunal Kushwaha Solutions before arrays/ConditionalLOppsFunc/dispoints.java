import java.util.Scanner;
public class dispoints {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the x and y coordinates of point 1");
        float a=in.nextFloat();
        float b=in.nextFloat();
        System.out.println("Enter the x and y coordinates of point 2");
        float c=in.nextFloat();
        float d=in.nextFloat();
        in.close();
        System.out.printf("Distance = %.2f",Dis(a,b,c,d));
    }
    static float Dis(float a, float b,float c,float d)
    {
        return(float) Math.sqrt(Math.pow((c-a),2)+Math.pow((d-b),2));
    }
}
