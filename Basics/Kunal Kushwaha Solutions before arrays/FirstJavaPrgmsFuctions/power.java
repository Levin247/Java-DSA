import java.util.Scanner;// Intermediate Java Programs
                        //Prgm No.7:Power in Java
public class power {
   public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter the base and exponent:");
    float a=in.nextFloat();
    float b=in.nextFloat();//Eg: I enter 1/3 for b then there comes in the terminal window a statement 
                           //stating that there is an Input mismatch exception.The thing here is that Java's Scanner 
                          // cannot understand fractions like 1/3 and cannot evaluate it by itself.It expects numeric
                          // type values like 2   ,   3.56f    , 4.567    like these so 1/3 is not a valid float or 
                          // double input , it's a string representing a mathematical expression and not a number.
                          // java doesn't auto-evaluate it.
                          
    in.close();
    System.out.println(Pow(a,b));
   } 
   static double Pow(float a, float b)
   {
    /*if(a==0)
    {
        if(b==0)
        return 1;
        else if(b>0)
        return Math.pow(a,b);
        else
        return Double.POSITIVE_INFINITY;
    }
    else if(a<0)
    {
        if(b>=0 || b<0)
        return Math.pow(a,b);
        else
        return 1;
    }
    else
    return Math.pow(a,b);*/
    // This what you have written is very filthy next will be the cleaned up version.

    if(a==0)
    {
        if(b==0)
        return 1;
        else if(b<0)
        return Double.POSITIVE_INFINITY;
        else      // This is basically if b is greater than 0.
        return 0;
    }
    return Math.pow(a,b);
   }
}
