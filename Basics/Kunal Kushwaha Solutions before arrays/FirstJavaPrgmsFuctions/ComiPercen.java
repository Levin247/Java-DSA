import java.util.Scanner;// Intermediate Prgms
                        //Prgm No.6:Frame a question for a java prgm to write based on this.
public class ComiPercen {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Total Sales and Comission earned");
        float ts=in.nextFloat();
        float c=in.nextFloat();
        in.close();
        System.out.println("Comission Percentage:"+comP(ts,c));
    }
    static float comP(float ts, float c)
    {
        return (float)c/ts*100;
    }
}
// When giving input as 0 and 0 I got NaN which stands for Not a Number because of how java handles 

